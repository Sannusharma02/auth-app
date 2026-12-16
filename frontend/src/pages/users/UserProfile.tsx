import React, { useState } from "react";
import { Card, CardContent } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Avatar, AvatarFallback, AvatarImage } from "@/components/ui/avatar";
import { Switch } from "@/components/ui/switch";
import {
  AlertDialog,
  AlertDialogAction,
  AlertDialogCancel,
  AlertDialogContent,
  AlertDialogDescription,
  AlertDialogFooter,
  AlertDialogHeader,
  AlertDialogTitle,
  AlertDialogTrigger,
} from "@/components/ui/alert-dialog";
import { Mail, User as UserIcon, ShieldCheck, Calendar, Pencil, Save, X } from "lucide-react";
import { motion } from "framer-motion";
import useAuth from "@/auth/store.ts";

const formatDate = (d?: string) => (d ? new Date(d).toDateString() : "—");
// ================= COMPONENT =================
export default function UserProfile() {
  const [isEdit, setIsEdit] = useState(false);
  const user = useAuth(state => state.user);
  const [password, setPassword] = useState("");

  // ✅ local editable form state
  const [form, setForm] = useState(user);

  if (!user || !form) {
    return <div className="p-6">No user found</div>;
  }

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target;
    setForm(prev => ({
      ...prev!,
      [name]: value,
    }));
  };

  const handleSave = () => {
    console.log("Updated profile:", form);
    console.log("Password update:", password || "unchanged");

    setPassword("");
    setIsEdit(false);
  };

  const handleCancel = () => {
    setForm(user);
    setPassword("");
    setIsEdit(false);
  };

  return (
      <div className="p-6 max-w-5xl mx-auto space-y-8">
        {/* HEADER */}
        <div className="flex items-center justify-between">
          <div>
            <h1 className="text-3xl font-extrabold">Profile</h1>
            <p className="text-zinc-600 dark:text-zinc-400">
              View & manage your account
            </p>
          </div>

          {!isEdit ? (
              <Button onClick={() => setIsEdit(true)} className="gap-2">
                <Pencil className="h-4 w-4" /> Edit
              </Button>
          ) : (
              <div className="flex gap-2">
                <Button onClick={handleSave} className="gap-2">
                  <Save className="h-4 w-4" /> Save
                </Button>
                <Button variant="outline" onClick={handleCancel} className="gap-2">
                  <X className="h-4 w-4" /> Cancel
                </Button>
              </div>
          )}
        </div>

        {/* PROFILE CARD */}
        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }}>
          <Card className="rounded-2xl bg-white/70 dark:bg-zinc-900/60 backdrop-blur border">
            <CardContent className="p-8 flex flex-col md:flex-row gap-8">
              {/* AVATAR */}
              <div className="flex flex-col items-center gap-4">
                <Avatar className="h-28 w-28 ring-4 ring-indigo-500/30">
                  <AvatarImage src={user.image} />
                  <AvatarFallback>U</AvatarFallback>
                </Avatar>

                {isEdit && (
                    <Button variant="outline" size="sm">
                      Change Photo
                    </Button>
                )}
              </div>

              {/* INFO */}
              <div className="flex-1 space-y-6">
                {!isEdit ? (
                    <>
                      <h2 className="text-2xl font-bold">{user.name}</h2>
                      <p className="text-zinc-600 dark:text-zinc-400">
                        {user.email}
                      </p>
                    </>
                ) : (
                    <div className="grid sm:grid-cols-2 gap-4">
                      <div>
                        <Label>Name</Label>
                        <Input
                            name="name"
                            value={form.name || ""}
                            onChange={handleChange}
                        />
                      </div>

                      <div>
                        <Label>Email</Label>
                        <Input
                            name="email"
                            value={form.email}
                            onChange={handleChange}
                        />
                      </div>

                      <div>
                        <Label>Provider</Label>
                        <Input value={form.provider} disabled />
                      </div>

                      <div className="flex items-center justify-between border rounded-xl px-4">
                        <Label>Enabled</Label>
                        <Switch
                            checked={form.enable}
                            onCheckedChange={(v) =>
                                setForm(prev => ({ ...prev!, enable: v }))
                            }
                        />
                      </div>

                      <div className="sm:col-span-2">
                        <Label>New Password</Label>
                        <Input
                            type="password"
                            placeholder="••••••••"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                        />
                        <p className="text-xs text-zinc-500 mt-1">
                          Leave blank to keep current password
                        </p>
                      </div>
                    </div>
                )}

                {/* DETAILS */}
                <div className="grid sm:grid-cols-2 gap-4">
                  <Info icon={Mail} label="Email" value={user.email} />
                  <Info icon={UserIcon} label="Provider" value={user.provider} />
                  <Info icon={Calendar} label="Created" value={formatDate(user.createdAt)} />
                  <Info icon={ShieldCheck} label="Updated" value={formatDate(user.updatedAt)} />
                </div>
              </div>
            </CardContent>
          </Card>
        </motion.div>

        {/* DELETE ACCOUNT */}
        {isEdit && (
            <AlertDialog>
              <AlertDialogTrigger asChild>
                <Button variant="destructive">Delete Account</Button>
              </AlertDialogTrigger>

              <AlertDialogContent>
                <AlertDialogHeader>
                  <AlertDialogTitle>
                    Are you absolutely sure?
                  </AlertDialogTitle>
                  <AlertDialogDescription>
                    This action cannot be undone. Your account and all data
                    will be permanently deleted.
                  </AlertDialogDescription>
                </AlertDialogHeader>

                <AlertDialogFooter>
                  <AlertDialogCancel>Cancel</AlertDialogCancel>
                  <AlertDialogAction
                      className="bg-red-600 hover:bg-red-700"
                      onClick={() => console.log("DELETE /me")}
                  >
                    Yes, delete my account
                  </AlertDialogAction>
                </AlertDialogFooter>
              </AlertDialogContent>
            </AlertDialog>
        )}
      </div>
  );
}

// ================= INFO ITEM =================
type InfoProps = {
  icon: React.ElementType;
  label: string;
  value: string;
};

function Info({ icon: Icon, label, value }: InfoProps) {
  return (
      <div className="flex items-center gap-3 p-4 rounded-xl border bg-white/60 dark:bg-zinc-900/40">
        <Icon className="h-4 w-4 text-indigo-500" />
        <div>
          <p className="text-xs text-zinc-500">{label}</p>
          <p className="font-medium">{value}</p>
        </div>
      </div>
  );
}
