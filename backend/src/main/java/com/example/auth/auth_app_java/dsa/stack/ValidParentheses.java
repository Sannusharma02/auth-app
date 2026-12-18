package com.example.auth.auth_app_java.dsa.stack;

import com.example.auth.auth_app_java.dsa.core.Difficulty;
import com.example.auth.auth_app_java.dsa.core.Inputs;
import com.example.auth.auth_app_java.dsa.core.Problem;
import com.example.auth.auth_app_java.dsa.core.ProblemInfo;
import com.example.auth.auth_app_java.dsa.core.Topic;
import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

@Component
public class ValidParentheses implements Problem {

    private static final ProblemInfo INFO = ProblemInfo.of("valid-parentheses", 20, "Valid Parentheses", Difficulty.EASY)
            .topics(Topic.STACK, Topic.STRINGS)
            .description("Given a string of ()[]{} brackets, return true if every bracket is closed by the right type in the right order.")
            .complexity("O(n)", "O(n)")
            .example(Map.of("s", "()[]{}"), true)
            .build();

    /** Solution: push the closing bracket we expect; every closing bracket must match the top of the stack. */
    public boolean isValid(String s) {
        Deque<Character> expectedClosers = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' -> expectedClosers.push(')');
                case '[' -> expectedClosers.push(']');
                case '{' -> expectedClosers.push('}');
                default -> {
                    if (expectedClosers.isEmpty() || expectedClosers.pop() != c) {
                        return false;
                    }
                }
            }
        }
        return expectedClosers.isEmpty();
    }

    @Override
    public ProblemInfo info() {
        return INFO;
    }

    @Override
    public Object run(Map<String, Object> input) {
        return isValid(Inputs.string(input, "s"));
    }
}
