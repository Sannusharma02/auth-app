
import { motion } from "framer-motion";
import { Button } from "../ui/button.tsx";
import { Card, CardContent, CardHeader, CardTitle } from "../ui/card.tsx";
import { ShieldCheck, Fingerprint, Lock, Zap, Globe, Users, type LucideIcon } from "lucide-react";
import { useNavigate } from "react-router";
import useAuth from "@/auth/store.ts";

function FuturisticAuthHome() {
    const navigate = useNavigate();
    const loggedIn = useAuth((state) => state.checkLogin());
    const getStarted = () => navigate(loggedIn ? "/dashboard" : "/signup");
    return (
        <div className="min-h-screen bg-linear-to-b from-white via-zinc-50 to-zinc-100 dark:from-black dark:via-zinc-950 dark:to-zinc-900 text-zinc-900 dark:text-zinc-100">
            {/* HERO / CTA */}
            <section className="relative overflow-hidden">
                <div className="absolute inset-0 bg-[radial-gradient(circle_at_top,rgba(99,102,241,0.25),transparent_60%)] dark:bg-[radial-gradient(circle_at_top,rgba(99,102,241,0.25),transparent_60%)]" />
                <div className="relative mx-auto max-w-7xl px-6 py-28 grid grid-cols-1 md:grid-cols-2 gap-12 items-center">
                    <motion.div
                        initial={{ opacity: 0, y: 20 }}
                        animate={{ opacity: 1, y: 0 }}
                        transition={{ duration: 0.6 }}
                    >
                        <h1 className="text-4xl md:text-6xl font-extrabold leading-tight">
                            Secure Authentication,
                            <span className="block text-indigo-400">Built for the Future</span>
                        </h1>
                        <p className="mt-6 text-lg text-zinc-600 dark:text-zinc-400 max-w-xl">
                            Passwordless, OAuth, and enterprise-grade security — all in one modern authentication platform.
                        </p>
                        <div className="mt-8 flex gap-4">
                            <Button size="lg" className="rounded-2xl" onClick={getStarted}>Get Started</Button>
                            <Button size="lg" variant="outline" className="rounded-2xl" onClick={() => navigate("/about")}>Learn More</Button>
                        </div>
                    </motion.div>

                    <motion.div
                        initial={{ opacity: 0, scale: 0.95 }}
                        animate={{ opacity: 1, scale: 1 }}
                        transition={{ duration: 0.6, delay: 0.2 }}
                        className="relative"
                    >
                        <div className="aspect-[4/3] rounded-2xl bg-linear-to-br from-indigo-500/20 to-cyan-500/10 border border-zinc-200 dark:border-white/10 shadow-2xl" />
                    </motion.div>
                </div>
            </section>

            {/* FEATURES */}
            <section className="mx-auto max-w-7xl px-6 py-24">
                <h2 className="text-3xl md:text-4xl font-bold text-center">Powerful Features</h2>
                <p className="text-center text-zinc-600 dark:text-zinc-400 mt-4 max-w-2xl mx-auto">
                    Everything you need to authenticate users securely and scale globally.
                </p>

                <div className="mt-16 grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-8">
                    <Feature icon={Fingerprint} title="Passwordless Login" desc="Magic links, OTPs, and biometrics for seamless access." />
                    <Feature icon={ShieldCheck} title="OAuth & SSO" desc="Google, GitHub, and enterprise SSO integrations." />
                    <Feature icon={Lock} title="Zero-Trust Security" desc="JWT, refresh tokens, rotation, and fine-grained roles." />
                    <Feature icon={Zap} title="Blazing Fast" desc="Optimized APIs with global edge-ready architecture." />
                    <Feature icon={Globe} title="Global Scale" desc="Deploy once, authenticate users worldwide." />
                    <Feature icon={Users} title="User Management" desc="Roles, permissions, sessions, and audit logs." />
                </div>
            </section>

            {/* HOW IT WORKS */}
            <section className="bg-zinc-100/60 dark:bg-zinc-100 dark:bg-zinc-950/60 border-y border-zinc-200/50 dark:border-white/5">
                <div className="mx-auto max-w-7xl px-6 py-24">
                    <h2 className="text-3xl md:text-4xl font-bold text-center">How It Works</h2>
                    <div className="mt-16 grid grid-cols-1 md:grid-cols-3 gap-8">
                        <Step index="01" title="Integrate SDK" desc="Drop-in SDKs for React, Angular, and backend frameworks." />
                        <Step index="02" title="Configure Providers" desc="Enable OAuth, passwordless, and roles in minutes." />
                        <Step index="03" title="Authenticate Securely" desc="Users log in securely with enterprise-grade protection." />
                    </div>
                </div>
            </section>

            {/* SECURITY */}
            <section className="mx-auto max-w-7xl px-6 py-24">
                <div className="grid grid-cols-1 md:grid-cols-2 gap-12 items-center">
                    <div>
                        <h2 className="text-3xl md:text-4xl font-bold">Security You Can Trust</h2>
                        <p className="mt-6 text-zinc-600 dark:text-zinc-400">
                            Built with modern standards like OAuth 2.1, OpenID Connect, and OWASP best practices.
                        </p>
                        <ul className="mt-6 space-y-3 text-zinc-300">
                            <li>• Encrypted tokens & secure cookie handling</li>
                            <li>• Refresh token rotation</li>
                            <li>• Rate limiting & brute-force protection</li>
                        </ul>
                    </div>
                    <div className="rounded-2xl border border-zinc-200 dark:border-white/10 bg-white/70 dark:bg-zinc-900/60 p-8 shadow-xl" />
                </div>
            </section>

            {/* FINAL CTA */}
            <section className="relative overflow-hidden">
                <div className="absolute inset-0 bg-[radial-gradient(circle_at_bottom,rgba(34,211,238,0.25),transparent_60%)]" />
                <div className="relative mx-auto max-w-7xl px-6 py-28 text-center">
                    <h2 className="text-3xl md:text-5xl font-extrabold">Start Securing Your App Today</h2>
                    <p className="mt-6 text-zinc-600 dark:text-zinc-400 max-w-2xl mx-auto">
                        Join developers building safer, faster authentication experiences.
                    </p>
                    <div className="mt-10 flex justify-center gap-4">
                        <Button size="lg" className="rounded-2xl" onClick={getStarted}>Create Free Account</Button>
                        <Button size="lg" variant="outline" className="rounded-2xl" onClick={() => navigate("/about")}>Contact Us</Button>
                    </div>
                </div>
            </section>

            {/* FOOTER */}
            <footer className="border-t border-zinc-200/50 dark:border-white/5 bg-zinc-950">
                <div className="mx-auto max-w-7xl px-6 py-10 flex flex-col md:flex-row justify-between items-center gap-4">
                    <p className="text-sm text-zinc-500">© 2025 AuthX. All rights reserved.</p>
                    <div className="flex gap-6 text-sm text-zinc-600 dark:text-zinc-400">
                        <a href="#" className="hover:text-white">Docs</a>
                        <a href="#" className="hover:text-white">Security</a>
                        <a href="#" className="hover:text-white">Privacy</a>
                    </div>
                </div>
            </footer>
        </div>
    );
}

function Feature({ icon: Icon, title, desc }: { icon: LucideIcon; title: string; desc: string }) {
    return (
        <Card className="bg-white/70 dark:bg-zinc-900/60 border-zinc-200 dark:border-white/10 rounded-2xl shadow-lg">
            <CardHeader>
                <Icon className="h-8 w-8 text-indigo-400" />
                <CardTitle className="mt-4">{title}</CardTitle>
            </CardHeader>
            <CardContent className="text-zinc-600 dark:text-zinc-400">{desc}</CardContent>
        </Card>
    );
}

function Step({ index, title, desc }: { index: string; title: string; desc: string }) {
    return (
        <div className="rounded-2xl border border-zinc-200 dark:border-white/10 bg-white/60 dark:bg-zinc-900/40 p-8">
            <div className="text-indigo-400 font-mono text-sm">{index}</div>
            <h3 className="mt-4 text-xl font-semibold">{title}</h3>
            <p className="mt-2 text-zinc-600 dark:text-zinc-400">{desc}</p>
        </div>
    );
}

export default FuturisticAuthHome;