package org.lovelyzoo;

import java.util.ArrayList;
import java.util.List;

// 46. Permutations
public class Permutations {
    List<List<Integer>> returnValue = new ArrayList<>();

    private void backtrack(int[] nums, List<Integer> tempValue) {
        if (tempValue.size() == nums.length) {
            returnValue.add(List.copyOf(tempValue));
        } else {
            for (int num : nums) {
                if (tempValue.contains(num)) {
                    continue;
                }
                tempValue.add(num);
                backtrack(nums, tempValue);
                tempValue.removeLast();
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        backtrack(nums, new ArrayList<Integer>());
        return returnValue;
    }
}
