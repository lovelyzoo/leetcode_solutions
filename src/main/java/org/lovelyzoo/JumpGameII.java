package org.lovelyzoo;

import java.util.ArrayList;
import java.util.List;

public class JumpGameII {
    public int jump(int[] nums) {
        List<Integer> jumps = new ArrayList<>(nums.length);
        jumps.add(0);
        for (int i = nums.length - 2; i >= 0; i--) {
            int jumpSize = nums[i];
            Integer jumpsNeeded = null;

            for (int jump = 1; jump <= jumpSize && jump <= jumps.size(); jump++) {
                Integer currentJumpsNeeded = jumps.get(jumps.size() - jump);
                if (currentJumpsNeeded != null) {
                    if(jumpsNeeded == null) {
                        jumpsNeeded = currentJumpsNeeded + 1;
                    } else {
                        jumpsNeeded = Math.min(jumpsNeeded, currentJumpsNeeded + 1);
                    }
                }
            }
            jumps.add(jumpsNeeded);
        }

        return jumps.get(jumps.size() - 1);
    }
}