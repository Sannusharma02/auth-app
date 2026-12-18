package com.example.auth.auth_app_java.dsa.arrays;

import com.example.auth.auth_app_java.dsa.core.Difficulty;
import com.example.auth.auth_app_java.dsa.core.Inputs;
import com.example.auth.auth_app_java.dsa.core.Problem;
import com.example.auth.auth_app_java.dsa.core.ProblemInfo;
import com.example.auth.auth_app_java.dsa.core.Topic;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class ContainsDuplicate implements Problem {

    private static final ProblemInfo INFO = ProblemInfo.of("contains-duplicate", 217, "Contains Duplicate", Difficulty.EASY)
            .topics(Topic.ARRAYS, Topic.HASHING)
            .description("Return true if any value appears at least twice in the array, false if all values are distinct.")
            .complexity("O(n)", "O(n)")
            .example(Map.of("nums", List.of(1, 2, 3, 1)), true)
            .build();

    /** Solution: a set rejects the second copy of a value. */
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public ProblemInfo info() {
        return INFO;
    }

    @Override
    public Object run(Map<String, Object> input) {
        return containsDuplicate(Inputs.intArray(input, "nums"));
    }
}
