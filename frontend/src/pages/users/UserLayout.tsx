import { Navigate, Outlet } from "react-router";
import useAuth from "@/auth/store.ts";

function UserLayout() {
    const checkLogin = useAuth((state) => state.checkLogin)
    if (checkLogin()) {
        return (
            <div>
                <Outlet />
            </div>
        );
    } else return <Navigate to={"/login"} />;
}


export default UserLayout;
