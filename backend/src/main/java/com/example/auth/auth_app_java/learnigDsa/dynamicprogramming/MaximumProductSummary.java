package com.example.auth.auth_app_java.learnigDsa.dynamicprogramming;

public class MaximumProductSummary {

    public static int maximumProductSummary(int[] nums){

        if (nums == null || nums.length == 0)
            return 0;
        int min = nums[0], max = nums[0], result = max;
        for(int i = 1; i <nums.length; i++) {
            int cur = nums[i];
            int temp = Math.max(cur, Math.max(max*cur,min*cur));
            min = Math.min(cur, Math.min(max*cur,min*cur));
            max = temp;
            result = Math.max(result, max);
        }
        return result;
    }

    void main(){
        System.out.println(maximumProductSummary(new int[]{2,3,-2,4}));
    }
}
