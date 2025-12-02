package org.lovelyzoo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// 15. 3Sum
public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> returnValue = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0; i < nums.length - 2; i++) {

            if (i > 0 && nums[i] == nums[i-1]) {
                continue;
            }

            if (nums[i] > 0) {
                break;
            }

            int iLowest = i + 1;
            int iHighest = nums.length - 1;
            int target = -nums[i];
            while (iLowest < iHighest) {
                int sum =  nums[iLowest] + nums[iHighest];
                if (sum == target) {
                    List<Integer> value = List.of(nums[i], nums[iLowest], nums[iHighest]);
                    returnValue.add(value);

                    iLowest++;
                    iHighest--;
                    while (iLowest < iHighest && nums[iLowest] == nums[iLowest - 1]) {
                        iLowest++;
                    }
                    while (iLowest < iHighest && nums[iHighest] == nums[iHighest + 1]) {
                        iHighest--;
                    }
                } else if (sum > target) {
                    iHighest--;
                } else {
                    iLowest++;
                }
            }
        }

        return returnValue;
    }
}