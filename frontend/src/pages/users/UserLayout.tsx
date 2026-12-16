import { Navigate, Outlet } from "react-router";
import useAuth from "@/auth/store.ts";
import { Spinner } from "@/components/ui/spinner.tsx";

function UserLayout() {
    // subscribe to the boolean itself so this re-renders when the session ends
    const authReady = useAuth((state) => state.authReady);
    const loggedIn = useAuth((state) => state.checkLogin());

    if (!authReady) {
        return (
            <div className="p-10 flex justify-center">
                <Spinner />
            </div>
        );
    }
    return loggedIn ? <Outlet /> : <Navigate to="/login" replace />;
}

export default UserLayout;
