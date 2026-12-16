import {
    BarChart,
    Bar,
    XAxis,
    YAxis,
    Tooltip,
    ResponsiveContainer,
    CartesianGrid,
} from "recharts";

const data = [
    { day: "Mon", logins: 120 },
    { day: "Tue", logins: 90 },
    { day: "Wed", logins: 150 },
    { day: "Thu", logins: 80 },
    { day: "Fri", logins: 170 },
    { day: "Sat", logins: 60 },
    { day: "Sun", logins: 110 },
];

export default function LoginBarChart() {
    return (
        <ResponsiveContainer width="100%" height="100%">
            <BarChart
                data={data}
                margin={{ top: 20, right: 20, left: 0, bottom: 0 }}
            >
                {/* Subtle grid */}
                <CartesianGrid
                    strokeDasharray="3 3"
                    stroke="currentColor"
                    className="text-zinc-200 dark:text-white/10"
                />

                {/* Axis styling */}
                <XAxis
                    dataKey="day"
                    axisLine={false}
                    tickLine={false}
                    tick={{ fill: "currentColor", fontSize: 12 }}
                    className="text-zinc-500 dark:text-zinc-400"
                />
                <YAxis
                    axisLine={false}
                    tickLine={false}
                    tick={{ fill: "currentColor", fontSize: 12 }}
                    className="text-zinc-500 dark:text-zinc-400"
                />

                {/* Tooltip */}
                <Tooltip
                    cursor={{ fill: "transparent" }}
                    contentStyle={{
                        background: "rgba(24,24,27,0.9)",
                        borderRadius: "12px",
                        border: "1px solid rgba(255,255,255,0.1)",
                        color: "#fff",
                    }}
                    labelStyle={{ color: "#a5b4fc" }}
                />

                {/* Gradient bar */}
                <defs>
                    <linearGradient id="loginGradient" x1="0" y1="0" x2="0" y2="1">
                        <stop offset="0%" stopColor="#6366f1" />
                        <stop offset="100%" stopColor="#22d3ee" />
                    </linearGradient>
                </defs>

                <Bar
                    dataKey="logins"
                    fill="url(#loginGradient)"
                    radius={[10, 10, 0, 0]}
                    maxBarSize={40}
                />
            </BarChart>
        </ResponsiveContainer>
    );
}
