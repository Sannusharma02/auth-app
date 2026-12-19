package com.example.auth.auth_app_java.learnigDsa.arrays;

import java.util.Arrays;

public class ProductOfArrayExceptSelf {

    public static int[] productOfArrayExceptSelf(int [] nums)
    {
        int[] result = new int[nums.length];        // [,,,] size 4
        Arrays.fill(result, 1);                 // [1,1,1,1] size 4
        int pre = 1, post = 1;
        for(int i = 0; i < nums.length; i++){       // i= 0
            result[i] = pre;                        // 1 = 1
            pre *= nums[i];                         // 1 = 1 * 1
        }
        for(int i = nums.length - 1; i >= 0; i--){  // i= 3
            result[i] *= post;                      // 6= 6*1
            post *= nums[i];                        // 1 = 1*4
        }
        return result;
    }

    void main() {
        int [] nums = {1,2,3,4};
        System.out.println(Arrays.toString(productOfArrayExceptSelf(nums)));
    }
}
