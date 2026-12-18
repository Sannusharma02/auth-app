package com.example.auth.auth_app_java.dsa.strings;

import com.example.auth.auth_app_java.dsa.core.Difficulty;
import com.example.auth.auth_app_java.dsa.core.Inputs;
import com.example.auth.auth_app_java.dsa.core.Problem;
import com.example.auth.auth_app_java.dsa.core.ProblemInfo;
import com.example.auth.auth_app_java.dsa.core.Topic;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ValidAnagram implements Problem {

    private static final ProblemInfo INFO = ProblemInfo.of("valid-anagram", 242, "Valid Anagram", Difficulty.EASY)
            .topics(Topic.STRINGS, Topic.HASHING)
            .description("Return true if the second string is a rearrangement of the letters of the first.")
            .complexity("O(n)", "O(k) where k is the number of distinct characters")
            .example(Map.of("s", "anagram", "t", "nagaram"), true)
            .build();

    /** Solution: count characters of s, then cancel them with the characters of t. */
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : s.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        for (char c : t.toCharArray()) {
            if (counts.merge(c, -1, Integer::sum) < 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ProblemInfo info() {
        return INFO;
    }

    @Override
    public Object run(Map<String, Object> input) {
        return isAnagram(Inputs.string(input, "s"), Inputs.string(input, "t"));
    }
}
