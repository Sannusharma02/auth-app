import { Navigate, Outlet } from "react-router";
import useAuth from "@/auth/store.ts";
import { Spinner } from "@/components/ui/spinner.tsx";

// Wraps /login and /signup: logged-in users are sent to the dashboard.
function GuestLayout() {
    const authReady = useAuth((state) => state.authReady);
    const loggedIn = useAuth((state) => state.checkLogin());

    if (!authReady) {
        return (
            <div className="p-10 flex justify-center">
                <Spinner />
            </div>
        );
    }
    return loggedIn ? <Navigate to="/dashboard" replace /> : <Outlet />;
}

export default GuestLayout;
