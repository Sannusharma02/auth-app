package com.example.auth.auth_app_java.learnigDsa.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumPractice {

    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[0];
    }

    public static int[] twoSumHashMap(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer partner = seen.get(target - nums[i]);
            if (partner != null) {
                return new int[]{partner, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[][] numsCases = {{2, 7, 11, 15}, {3, 2, 4}, {3, 3}, {-1, -2, -3, -4, -5}, {0, 4, 3, 0}};
        int[] targets = {9, 6, 6, -8, 0};
        int[][] expected = {{0, 1}, {1, 2}, {0, 1}, {2, 4}, {0, 3}};

        int passed = 0;
        for (int i = 0; i < numsCases.length; i++) {
            int[] actual = twoSum(numsCases[i], targets[i]);
            boolean ok = Arrays.equals(actual, expected[i]);
            if (ok) passed++;
            System.out.printf("%s  nums=%s target=%d -> %s (expected %s)%n", ok ? "PASS" : "FAIL", Arrays.toString(numsCases[i]), targets[i], Arrays.toString(actual), Arrays.toString(expected[i]));
        }
        System.out.println(passed + "/" + numsCases.length + " passed");

        int[] mine = {5, 1, 8, 3};
        System.out.println("mine -> " + Arrays.toString(twoSum(mine, 11)));
    }
}
