import { Outlet } from "react-router";
import { Toaster } from "react-hot-toast";
import Navbar from "@/components/shared/Navbar.tsx";

function RootLayout() {
  return (
    <div>
      <Toaster />
      <Navbar />
      <Outlet />
    </div>
  );
}

export default RootLayout;
