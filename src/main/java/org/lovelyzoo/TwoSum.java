package org.lovelyzoo;

import java.lang.reflect.Array;

public class TwoSum {
    int[] twoSum(int[] nums, int target) {
        int[] returnValue = new int[2];

        int i = 0;
        int j = 1;
        for (;i<nums.length -1; i++) {
            for(j=i+1; j< nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    returnValue[0] = i;
                    returnValue[1] = j;
                    return returnValue;
                }
            }
        }

        return returnValue;
    }
}
