import {create} from 'zustand';
import type User from "@/models/User.ts";
import {loginUser, logoutUser, refreshToken} from "@/services/AuthService.ts";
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
    // false until the first session check on app start has finished (not persisted)
    authReady: boolean;
    login: (loginData: LoginData) => Promise<LoginResponseData>;
    logout: (silent?: boolean) => Promise<void>;
    checkLogin: () => boolean;
    initAuth: () => Promise<void>;
    changeLocalLoginData: (
        accessToken: string | null,
        user: User | null,
        authStatus: boolean,
        authLoading?: boolean,
    ) => void;
};

let initPromise: Promise<void> | null = null;

// main logic for global state
const useAuth = create<AuthState>()(
    persist(
        (set, get) => ({
            accessToken: null,
            user: null,
            authStatus: false,
            authLoading: false,
            authReady: false,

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

            // Runs once on app start. The access token is NOT stored in localStorage,
            // so after a page reload we ask the server (refresh cookie) for a new one.
            initAuth: () => {
                if (get().authReady) return Promise.resolve();
                if (initPromise) return initPromise;
                initPromise = (async () => {
                    const {accessToken, authStatus} = get();
                    if (accessToken || !authStatus) {
                        // nothing to restore (never logged in, or token already in memory)
                        if (!accessToken) set({user: null});
                        set({authReady: true});
                        return;
                    }
                    try {
                        const res = await refreshToken();
                        set({accessToken: res.accessToken, user: res.user, authStatus: true});
                    } catch {
                        set({accessToken: null, user: null, authStatus: false});
                    } finally {
                        set({authReady: true});
                    }
                })();
                return initPromise;
            },

            changeLocalLoginData: (accessToken, user, authStatus, authLoading = false) => {
                set({accessToken, user, authStatus, authLoading});
            },
        }),
        {
            name: LOCAL_KEY,
            // keep the access token out of localStorage (XSS can read it there)
            partialize: (state) => ({user: state.user, authStatus: state.authStatus}),
        }
    )
);

export default useAuth;
