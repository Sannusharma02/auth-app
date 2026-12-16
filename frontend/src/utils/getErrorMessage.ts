import axios from "axios";

// Turns any error thrown by an axios call into a message that is safe to show the user.
export function getErrorMessage(error: unknown): string {
    if (!axios.isAxiosError(error)) return "Something went wrong";

    // no response at all: server is down, CORS blocked, or no internet
    if (!error.response) return "Cannot reach the server. Please try again.";

    const {status, data} = error.response;
    const serverMessage: string | undefined = data?.message;

    // 5xx: never show raw server internals to the user
    if (status >= 500) return "Server error. Please try again later.";

    if (status === 401) return serverMessage ?? "Unauthorized. Please log in again.";
    if (status === 403) return serverMessage ?? "You don't have permission to do this.";
    if (status === 404) return serverMessage ?? "Not found.";

    // 400 and everything else: the backend's own message (wrong password, email exists, ...)
    return serverMessage ?? "Request failed. Please check your input.";
}