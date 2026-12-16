import { useEffect } from "react";
import { Outlet } from "react-router";
import { Toaster } from "react-hot-toast";
import Navbar from "@/components/shared/Navbar.tsx";
import useAuth from "@/auth/store.ts";

function RootLayout() {
  const initAuth = useAuth((state) => state.initAuth);

  // restore the session once when the app starts
  useEffect(() => {
    void initAuth();
  }, [initAuth]);

  return (
    <div>
      <Toaster />
      <Navbar />
      <Outlet />
    </div>
  );
}

export default RootLayout;
