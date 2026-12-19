package com.example.auth.auth_app_java.learnigDsa.arrays;

public class MaximumSubarray {

    public static int maximumSubarray(int[] nums){

        int currSum = 0;
        int maxSum = 0;
        for (int i = 1; i < nums.length; i++) {
            currSum = Math.max(nums[i], currSum + nums[i]);
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }

    void main() {
        System.out.println(maximumSubarray(new int[]{-1,2,-3,4,5}));
    }
}
