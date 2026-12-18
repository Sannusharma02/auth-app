package com.example.auth.auth_app_java.dsa.core;

import java.util.Map;

/**
 * One practice problem. Implement this, annotate the class with {@code @Component}, and it is
 * registered automatically in {@link ProblemRegistry}.
 */
public interface Problem {

    /** Metadata for lists and forms. Build it once and keep it in a static field. */
    ProblemInfo info();

    /**
     * Adapter used by the API/UI. Read the arguments from {@code input} with {@link Inputs}, call your
     * LeetCode-style method and return its result. Throw {@link IllegalArgumentException} for bad input.
     * The result must be JSON-friendly: numbers, strings, booleans, arrays or lists of those.
     */
    Object run(Map<String, Object> input);
}
