import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card.tsx";
import { Button} from "@/components/ui/button.tsx";
import { Users, ShieldCheck, Clock, Activity, type LucideIcon } from "lucide-react";
import { getErrorMessage } from "@/utils/getErrorMessage";
import { motion } from "framer-motion";
import LoginBarChart from "@/components/shared/LoginBarChart.tsx"
// import useAuth from "@/auth/store"
import {useState} from "react";
import type User from "@/models/User.ts";
import {getCurrentUser} from "@/services/AuthService.ts";
import toast from "react-hot-toast";

function StatCard({ title, value, icon: Icon }: { title: string; value: string; icon: LucideIcon }) {
  return (
      <motion.div
          initial={{ opacity: 0, y: 20 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.4 }}
      >
        <Card className="rounded-2xl bg-white/70 dark:bg-zinc-900/60 border-zinc-200 dark:border-white/10 backdrop-blur shadow">
          <CardHeader className="flex flex-row items-center justify-between pb-2">
            <CardTitle className="text-sm font-medium text-zinc-600 dark:text-zinc-400">
              {title}
            </CardTitle>
            <Icon className="h-5 w-5 text-indigo-500" />
          </CardHeader>
          <CardContent>
            <div className="text-3xl font-bold">{value}</div>
          </CardContent>
        </Card>
      </motion.div>
  );
}

export default function UserHome() {

  // const user = useAuth(state => state.user);
  const [user1,setUser1] =useState<User | null >(null);

  const getUserData= async ()=>{
    try {
      const user1 = await getCurrentUser();
      toast.success("success");

      setUser1(user1);
    } catch (e) {
      toast.error(getErrorMessage(e));
    }
  }

  return (
      <div className="p-6 space-y-8">
        {/* Header */}
        <div>
          <h1 className="text-3xl font-extrabold">Dashboard</h1>
          <p className="text-zinc-600 dark:text-zinc-400 mt-1">
            Overview of your authentication activity
          </p>
        </div>


        {/* Stats */}
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
          <StatCard title="Total Logins" value="1,245" icon={Users} />
          <StatCard title="Active Sessions" value="12" icon={Activity} />
          <StatCard title="Security Events" value="3" icon={ShieldCheck} />
          <StatCard title="Last Login" value="2 hours ago" icon={Clock} />
        </div>


        {/* Charts Section */}
        <Card className="rounded-2xl bg-white/70 dark:bg-zinc-900/60 border-zinc-200 dark:border-white/10 backdrop-blur shadow">
          <CardHeader>
            <CardTitle>Login Activity (Last 7 Days)</CardTitle>
          </CardHeader>
          <CardContent className="h-75">
            <LoginBarChart/>
          </CardContent>
        </Card>


        {/* Activity Section */}
        <Card className="rounded-2xl bg-white/70 dark:bg-zinc-900/60 border-zinc-200 dark:border-white/10 backdrop-blur shadow">
          <CardHeader>
            <CardTitle>Recent Activity</CardTitle>
          </CardHeader>
          <CardContent>
            <ul className="space-y-4 text-sm">
              <li className="flex justify-between">
                <span className="text-zinc-600 dark:text-zinc-400">Logged in from Chrome (India)</span>
                <span className="text-zinc-500">2h ago</span>
              </li>
              <li className="flex justify-between">
                <span className="text-zinc-600 dark:text-zinc-400">Password changed</span>
                <span className="text-zinc-500">1 day ago</span>
              </li>
              <li className="flex justify-between">
                <span className="text-zinc-600 dark:text-zinc-400">New device verified</span>
                <span className="text-zinc-500">3 days ago</span>
              </li>
            </ul>
          </CardContent>
        </Card>


        {/* Quick Actions */}
        <div className="flex flex-wrap gap-4">
          <Button className="rounded-xl">View Sessions</Button>
          <Button onClick={getUserData} variant="outline" className="rounded-xl">get Current User</Button>
          <Button variant="outline" className="rounded-xl">Security Settings</Button>
        </div>
        <p>{user1?.name}</p>
      </div>
  );
}

