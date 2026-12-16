import {Link, NavLink,useNavigate} from "react-router";
import {Button} from "@/components/ui/button.tsx";
import logo from "@/assets/logo.png";
import useAuth from "@/auth/store.ts";

function Navbar() {
    const checkLogin = useAuth((state) => state.checkLogin());
    const user = useAuth(state => state.user);
    const authReady = useAuth(state => state.authReady);
    const logout = useAuth(state => state.logout);
    const navigate = useNavigate();
    return (
        <nav
            className="py-5 dark:border-b border-gray-700 md:py-0 flex md:flex-row gap-4 md:gap-0 flex-col md:h-14 justify-around items-center">
            <div className="font-semibold items-center flex gap-2">
                <img src={logo} alt="Auth App Java logo" className="h-8 w-8 rounded-md"/>
                <span className="text-base tracking-tight">Auth App Java</span>
            </div>
            <div className={`flex gap-4 items-center ${authReady ? "" : "invisible"}`}>
                <Link to="/">Home</Link>
                {checkLogin ? (
                    <>
                        <NavLink to={"/dashboard/profile"}>{user?.name}</NavLink>
                        <Button onClick={() => {logout();navigate("/")}} size={"sm"} className="cursor-pointer" variant={"outline"}>Logout</Button>
                    </>
                ) : (
                 <>
                     <NavLink to={"/login"}>
                         <Button size="sm" className="cursor-pointer" variant="outline">
                             Login
                         </Button>
                     </NavLink>
                     <NavLink to={"/signup"}>
                         <Button size="sm" className="cursor-pointer" variant="outline">
                             Signup
                         </Button>
                     </NavLink>
                 </>
                )}
            </div>
        </nav>
    );
}

export default Navbar;
