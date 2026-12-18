package com.example.auth.auth_app_java.dsa.arrays;

import com.example.auth.auth_app_java.dsa.core.Difficulty;
import com.example.auth.auth_app_java.dsa.core.Inputs;
import com.example.auth.auth_app_java.dsa.core.Problem;
import com.example.auth.auth_app_java.dsa.core.ProblemInfo;
import com.example.auth.auth_app_java.dsa.core.Topic;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class MaximumSubarray implements Problem {

    private static final ProblemInfo INFO = ProblemInfo.of("maximum-subarray", 53, "Maximum Subarray", Difficulty.MEDIUM)
            .topics(Topic.ARRAYS, Topic.DYNAMIC_PROGRAMMING)
            .description("Find the contiguous subarray with the largest sum and return that sum (Kadane's algorithm).")
            .complexity("O(n)", "O(1)")
            .example(Map.of("nums", List.of(-2, 1, -3, 4, -1, 2, 1, -5, 4)), 6)
            .build();

    /** Solution (Kadane): at each element either extend the running subarray or start a new one. */
    public int maxSubArray(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("nums must not be empty");
        }
        int best = nums[0];
        int current = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    @Override
    public ProblemInfo info() {
        return INFO;
    }

    @Override
    public Object run(Map<String, Object> input) {
        return maxSubArray(Inputs.intArray(input, "nums"));
    }
}
