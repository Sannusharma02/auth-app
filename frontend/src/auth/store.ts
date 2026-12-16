import {create} from 'zustand';
import type User from "@/models/User.ts";
import {loginUser, logoutUser} from "@/services/AuthService.ts";
import type LoginData from "@/models/LoginData.ts";
import type LoginResponseData from "@/models/LoginResponseData.ts";
import {persist} from "zustand/middleware";

const LOCAL_KEY = "app_state";

// global auth state
type AuthState = {
    accessToken: string | null;
    user: User | null;
    authStatus: boolean;
    authLoading: boolean;
    login: (loginData: LoginData) => Promise<LoginResponseData>;
    logout: (silent?: boolean) => Promise<void>;
    checkLogin: () => boolean | undefined;
    changeLocalLoginData: (
        accessToken: string | null,
        user: User | null,
        authStatus: boolean,
        authLoading?: boolean,
    ) => void;
};

// main logic for global state
const useAuth = create<AuthState>()(
    persist(
        (set, get) => ({
            accessToken: null,
            user: null,
            authStatus: false,
            authLoading: false,

            login: async (loginData) => {
                set({authLoading: true});
                try {
                    const data = await loginUser(loginData);
                    set({
                        accessToken: data.accessToken,
                        user: data.user,
                        authStatus: true,
                    });
                    return data;
                } finally {
                    set({authLoading: false});
                }
            },

            logout: async () => {
                set({authLoading: true});
                try {
                    await logoutUser();
                } catch (error) {
                    console.error("Logout request failed", error);
                } finally {
                    set({
                        accessToken: null,
                        user: null,
                        authStatus: false,
                        authLoading: false,
                    });
                }
            },
            checkLogin: () => !!(get().accessToken && get().authStatus),
            changeLocalLoginData: (accessToken, user, authStatus, authLoading = false) => {
                set({accessToken, user, authStatus, authLoading});
            },
        }),
        {
            name: LOCAL_KEY,
        }
    )
);

export default useAuth;