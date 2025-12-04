package org.lovelyzoo;

import java.util.HashMap;
import java.util.Map;

// 169. Majority Element
public class MajorityElement {
    Map<Integer, Integer> intCounts;
    public int majorityElement(int[] nums) {
        intCounts = new HashMap<>();
        int halfLength = nums.length / 2;

        for(int num : nums) {
            Integer currentCount = intCounts.getOrDefault(num, 0);
            currentCount++;
            if (currentCount > halfLength) {
                return num;
            }
            intCounts.put(num, currentCount);
        }

        return 0;
    }
}
