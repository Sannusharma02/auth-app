package com.example.auth.auth_app_java.dsa.core;

import java.util.List;
import java.util.Map;

/**
 * Reads typed values from the loosely-typed input map (what Jackson gives you from a JSON body).
 * Bad or missing values throw {@link IllegalArgumentException}, which your
 * GlobalExceptionalHandler already maps to HTTP 400.
 */
public final class Inputs {

    /** Safety cap so a future public endpoint cannot be fed huge arrays or strings. */
    public static final int MAX_LENGTH = 100_000;

    private Inputs() {
    }

    public static int integer(Map<String, Object> input, String key) {
        return toInt(require(input, key), key);
    }

    public static int[] intArray(Map<String, Object> input, String key) {
        Object value = require(input, key);
        if (value instanceof int[] array) {
            checkLength(array.length, key);
            return array;
        }
        if (value instanceof List<?> list) {
            checkLength(list.size(), key);
            int[] result = new int[list.size()];
            for (int i = 0; i < result.length; i++) {
                result[i] = toInt(list.get(i), key);
            }
            return result;
        }
        throw invalid(key, "an array of integers");
    }

    public static String string(Map<String, Object> input, String key) {
        Object value = require(input, key);
        if (value instanceof String text) {
            checkLength(text.length(), key);
            return text;
        }
        throw invalid(key, "a string");
    }

    private static Object require(Map<String, Object> input, String key) {
        Object value = input == null ? null : input.get(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing input '" + key + "'");
        }
        return value;
    }

    private static int toInt(Object value, String key) {
        if (value instanceof Number number) {
            long asLong = number.longValue();
            if (asLong == number.doubleValue() && asLong >= Integer.MIN_VALUE && asLong <= Integer.MAX_VALUE) {
                return (int) asLong;
            }
        }
        throw invalid(key, "made of whole numbers that fit in an int");
    }

    private static void checkLength(int length, String key) {
        if (length > MAX_LENGTH) {
            throw new IllegalArgumentException("Input '" + key + "' is too long (max " + MAX_LENGTH + ")");
        }
    }

    private static IllegalArgumentException invalid(String key, String expected) {
        return new IllegalArgumentException("Input '" + key + "' must be " + expected);
    }
}
