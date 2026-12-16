import { Navigate, Outlet } from "react-router";
import useAuth from "@/auth/store.ts";

// Usage (inside the dashboard route):
//   <Route element={<RequireRole roles={["ROLE_ADMIN"]} />}>
//     <Route path="admin" element={<AdminPage />} />
//   </Route>
// Role names must match what your backend sends in user.roles[].name.
function RequireRole({ roles }: { roles: string[] }) {
    const user = useAuth((state) => state.user);
    const allowed = user?.roles?.some((r) => roles.includes(r.name));
    return allowed ? <Outlet /> : <Navigate to="/dashboard" replace />;
}

export default RequireRole;
