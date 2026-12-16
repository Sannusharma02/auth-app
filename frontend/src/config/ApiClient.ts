import axios, { type InternalAxiosRequestConfig } from "axios";
import useAuth from "@/auth/store.ts";
import { refreshToken } from "@/services/AuthService.ts";

const apiClient = axios.create({
    baseURL: import.meta.env.VITE_API_BASE_URL || "http://localhost:8083/api/v1",
    headers: { "Content-Type": "application/json" },
    withCredentials: true,
    timeout: 10000,
});

type RetryConfig = InternalAxiosRequestConfig & { _retry?: boolean };

apiClient.interceptors.request.use((config) => {
    const accessToken = useAuth.getState().accessToken;
    if (accessToken) config.headers.Authorization = `Bearer ${accessToken}`;
    return config;
});

let isRefreshing = false;
let pending: Array<(token: string | null) => void> = [];

const queueRequest = (cb: (token: string | null) => void) => pending.push(cb);
const resolveQueue = (token: string | null) => {
    pending.forEach((cb) => cb(token));
    pending = [];
};

apiClient.interceptors.response.use(
    (response) => response,
    async (error) => {
        const original = error.config as RetryConfig | undefined;
        const is401 = error.response?.status === 401;
        const isAuthUrl = original?.url?.includes("/auth/");

        if (!original || !is401 || original._retry || isAuthUrl) {
            return Promise.reject(error);
        }
        original._retry = true;

        if (isRefreshing) {
            return new Promise((resolve, reject) => {
                queueRequest((newToken) => {
                    if (!newToken) return reject(error);
                    original.headers.Authorization = `Bearer ${newToken}`;
                    resolve(apiClient(original));
                });
            });
        }

        isRefreshing = true;
        try {
            const res = await refreshToken();
            if (!res.accessToken) throw new Error("Refresh token failed.");
            useAuth.getState().changeLocalLoginData(res.accessToken, res.user, true);
            resolveQueue(res.accessToken);
            original.headers.Authorization = `Bearer ${res.accessToken}`;
            return apiClient(original);
        } catch (e) {
            resolveQueue(null);
            useAuth.getState().logout();
            return Promise.reject(e);
        } finally {
            isRefreshing = false;
        }
    }
);

export default apiClient;