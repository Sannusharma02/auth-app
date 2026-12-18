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
public class BinarySearch implements Problem {

    private static final ProblemInfo INFO = ProblemInfo.of("binary-search", 704, "Binary Search", Difficulty.EASY)
            .topics(Topic.BINARY_SEARCH, Topic.ARRAYS)
            .description("Given a sorted array and a target, return the index of the target or -1 if it is not present.")
            .complexity("O(log n)", "O(1)")
            .example(Map.of("nums", List.of(-1, 0, 3, 5, 9, 12), "target", 9), 4)
            .build();

    /** Solution: halve the search range each step; the array must be sorted ascending. */
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    @Override
    public ProblemInfo info() {
        return INFO;
    }

    @Override
    public Object run(Map<String, Object> input) {
        return search(Inputs.intArray(input, "nums"), Inputs.integer(input, "target"));
    }
}
