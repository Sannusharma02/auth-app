import type RegisterData from "@/models/RegisterData.ts";
import apiClient from "@/config/ApiClient.ts";
import type LoginData from "@/models/LoginData.ts";
import type LoginResponseData from "@/models/LoginResponseData.ts";

// register functions
export const registerUser = async (signupData: RegisterData) => {
    const response = await apiClient.post(`/auth/register`, signupData);
    return response.data;
};

//login
export const loginUser = async (loginData: LoginData) => {
    const response = await apiClient.post<LoginResponseData>(`/auth/login`, loginData);
    return response.data;
}

//logout
export const logoutUser = async () => {
    const response = await apiClient.post(`/auth/logout`);
    return response.data;
}

//get current login user
export const getCurrentUser = async () => {
    const response = await apiClient.get(`/users/me`);
    return response.data;
}


export const refreshToken = async () => {
    const response = await apiClient.post<LoginResponseData>(`/auth/refresh`);
    return response.data;
};
//apis

