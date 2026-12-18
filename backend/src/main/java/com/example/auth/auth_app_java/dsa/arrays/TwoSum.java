package com.example.auth.auth_app_java.dsa.arrays;

import com.example.auth.auth_app_java.dsa.core.Difficulty;
import com.example.auth.auth_app_java.dsa.core.Inputs;
import com.example.auth.auth_app_java.dsa.core.Problem;
import com.example.auth.auth_app_java.dsa.core.ProblemInfo;
import com.example.auth.auth_app_java.dsa.core.Topic;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class TwoSum implements Problem {

    private static final ProblemInfo INFO = ProblemInfo.of("two-sum", 1, "Two Sum", Difficulty.EASY)
            .topics(Topic.ARRAYS, Topic.HASHING)
            .description("Given an array of integers and a target, return the indices of the two numbers that add up to the target.")
            .complexity("O(n)", "O(n)")
            .example(Map.of("nums", List.of(2, 7, 11, 15), "target", 9), new int[]{0, 1})
            .build();

    /** Solution: remember every value we have seen; look for the missing partner. */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer partnerIndex = seen.get(target - nums[i]);
            if (partnerIndex != null) {
                return new int[]{partnerIndex, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    @Override
    public ProblemInfo info() {
        return INFO;
    }

    @Override
    public Object run(Map<String, Object> input) {
        return twoSum(Inputs.intArray(input, "nums"), Inputs.integer(input, "target"));
    }
}
