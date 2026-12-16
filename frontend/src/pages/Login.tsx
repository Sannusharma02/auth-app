import {motion} from "framer-motion";
import {NavLink, useNavigate} from "react-router";
import {Mail, Lock, CircleAlertIcon} from "lucide-react";
import {Button} from "@/components/ui/button.tsx";
import {
    Card,
    CardContent,
    CardDescription,
    CardHeader,
    CardTitle,
} from "@/components/ui/card.tsx";
import {Input} from "@/components/ui/input.tsx";
import {Label} from "@/components/ui/label.tsx";
import {Separator} from "@/components/ui/separator.tsx";
import OAuth2Buttons from "@/components/OAuth2Buttons.tsx";
import type LoginData from "@/models/LoginData.ts";
import {type ChangeEvent, type SubmitEvent, useState} from "react";
import toast from "react-hot-toast";
import {loginSchema, type LoginFormErrors} from "@/validations/loginSchema";
// import {loginUser} from "@/services/AuthService.ts";
import {Alert, AlertTitle} from "@/components/ui/alert.tsx";
import {getErrorMessage} from "@/utils/getErrorMessage";
import {Spinner} from "@/components/ui/spinner.tsx";
import useAuth from "@/auth/store.ts";

function Login() {
    const [loginData, setLoginData] = useState<LoginData>({
        email: "",
        password: "",
    });
    const [loading, setLoading] = useState<boolean>(false);
    const [errors, setErrors] = useState<LoginFormErrors>({});
    const [serverError, setServerError] = useState<string | null>(null);
    const navigate = useNavigate();
    const login = useAuth((state) => state.login)


    const handleInputChange = (event: ChangeEvent<HTMLInputElement>) => {
        const {name, value} = event.target;
        setLoginData((prev) => ({...prev, [name]: value}));
        setErrors((prev) => ({...prev, [name]: undefined}));
        setServerError(null);
    };

    const handleFormSubmit = async (event: SubmitEvent) => {
        event.preventDefault();
        setServerError(null);

        // validate with zod
        const result = loginSchema.safeParse(loginData);
        if (!result.success) {
            const fieldErrors: LoginFormErrors = {};
            for (const issue of result.error.issues) {
                const field = issue.path[0] as keyof LoginFormErrors;
                if (!fieldErrors[field]) fieldErrors[field] = issue.message;
            }
            setErrors(fieldErrors);
            toast.error(result.error.issues[0].message);
            return;
        }

        try {
            setLoading(true);
            await login(loginData)
            // await loginUser(result.data);
            toast.success("Login successful");
            navigate("/dashboard");
        } catch (e) {
            const message = getErrorMessage(e);
            setServerError(message);
            toast.error(message);
        } finally {
            setLoading(false);
        }
    };

    return (
        <div
            className="min-h-screen flex items-center justify-center bg-linear-to-b from-white via-zinc-50 to-zinc-100 dark:from-black dark:via-zinc-950 dark:to-zinc-900 px-4">
            <motion.div
                initial={{opacity: 0, y: 30}}
                animate={{opacity: 1, y: 0}}
                transition={{duration: 0.6}}
                className="w-full max-w-md"
            >
                <Card
                    className="rounded-2xl shadow-2xl border-zinc-200 dark:border-white/10 bg-white/70 dark:bg-zinc-900/60 backdrop-blur">
                    <CardHeader className="text-center">
                        <CardTitle className="text-3xl font-extrabold">Welcome Back</CardTitle>
                        <CardDescription className="text-zinc-600 dark:text-zinc-400">
                            Sign in to continue to your secure dashboard
                        </CardDescription>
                    </CardHeader>

                    <form onSubmit={handleFormSubmit} noValidate className="mt-8 space-y-6">
                        <CardContent className="space-y-6">
                            {serverError && (
                                <Alert
                                    variant="destructive"
                                    className="rounded-xl border-red-500/30 bg-red-500/10 py-2.5"
                                >
                                    <CircleAlertIcon/>
                                    <AlertTitle className="line-clamp-none">{serverError}</AlertTitle>
                                </Alert>
                            )}
                            {/* Email */}
                            <div className="space-y-2">
                                <Label htmlFor="email">Email</Label>
                                <div className="relative">
                                    <Mail className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-zinc-400"/>
                                    <Input
                                        id="email"
                                        name="email"
                                        type="email"
                                        placeholder="you@example.com"
                                        className="pl-10 rounded-xl"
                                        value={loginData.email}
                                        onChange={handleInputChange}
                                        aria-invalid={!!errors.email}
                                    />
                                </div>
                                {errors.email && <p className="text-sm text-red-500">{errors.email}</p>}
                            </div>

                            {/* Password */}
                            <div className="space-y-2">
                                <Label htmlFor="password">Password</Label>
                                <div className="relative">
                                    <Lock className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-zinc-400"/>
                                    <Input
                                        id="password"
                                        name="password"
                                        type="password"
                                        placeholder="••••••••"
                                        className="pl-10 rounded-xl"
                                        value={loginData.password}
                                        onChange={handleInputChange}
                                        aria-invalid={!!errors.password}
                                    />
                                </div>
                                {errors.password && <p className="text-sm text-red-500">{errors.password}</p>}
                            </div>

                            <Button disabled={loading} className="w-full cursor-pointer rounded-2xl">{loading ? (<>
                                <Spinner/> Please Wait...</>) : ("Login")}</Button>

                            {/* Divider */}
                            <div className="relative">
                                <Separator/>
                                <span
                                    className="absolute left-1/2 -translate-x-1/2 -top-2 bg-white dark:bg-zinc-900 px-2 text-xs text-zinc-500">
                  OR
                </span>
                            </div>

                            <OAuth2Buttons/>

                            <p className="text-center text-sm text-zinc-600 dark:text-zinc-400">
                                Don’t have an account?{" "}
                                <NavLink to="/signup" className="font-medium text-indigo-500 hover:underline">
                                    Sign up
                                </NavLink>
                            </p>
                        </CardContent>
                    </form>
                </Card>

            </motion.div>
        </div>
    );
}

export default Login;