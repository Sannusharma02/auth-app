package com.example.auth.auth_app_java.learnigDsa.arrays;

import java.util.Arrays;

public class DuplicateInteger {
//    public static boolean containsDuplicate(int[] num){
//        Set<Integer> set = new HashSet<>();
//        for (int j : num) {
//            if (set.contains(j))
//                return true;
//            else
//                set.add(j);
//        }
//        return false;
//    }

//    public static boolean containsDuplicate(int[] num){
//        Set<Integer> set = new HashSet<>();
//        for (int j : num) {
//            if (!set.add(j)) return true;
//        }
//        return false;
//    }

    public static boolean containsDuplicate(int[] num){
        return Arrays.stream(num).distinct().count() != num.length;
    }

    void main() {
        System.out.println("Contains Duplicate: " + containsDuplicate(new int[]{1,2,3,3}));
    }
}
