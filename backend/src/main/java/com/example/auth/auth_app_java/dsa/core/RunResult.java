package com.example.auth.auth_app_java.dsa.core;

import java.util.Map;

/** What a "run" endpoint returns: the input actually used, the output and how long the solution took. */
public record RunResult(
        String slug,
        Map<String, Object> input,
        Object output,
        long elapsedMicros
) {
}
