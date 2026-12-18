package com.example.auth.auth_app_java.learnigDsa.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();
        for(int i =0; i< nums.length;i++ ){
            int result = target - nums[i];
            if(map.containsKey(result)){
                return new int[]{map.get(result), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
    public static void main() {
        int[] sum = {2,7,11,15};
        int target = 13;
        int[] result = twoSum(sum, target);
        System.out.println(Arrays.toString(result));
    }
}
