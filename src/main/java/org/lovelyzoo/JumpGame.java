package org.lovelyzoo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 55. Jump Game
 * Recursive memoisation is not much more efficient than my previous solution
 * There is a greedy 5 line solution on leetcode which is very performant
 */
public class JumpGame {
    private List<Boolean> canJumpFromHere;

    private boolean checkJump(int[] nums, int location) {

        Boolean canJumpMemo = canJumpFromHere.get(location);
        if (canJumpMemo != null) {
            return canJumpMemo;
        }

        if (location + nums[location] >= nums.length - 1) {
            canJumpFromHere.set(location, true);
            return true;
        }

        for(int i = 1; i <= nums[location]; i++) {
            if (checkJump(nums, location + i)) {
                return true;
            }
        }

        canJumpFromHere.set(location, false);
        return false;
    }
    public boolean canJump(int[] nums) {
        canJumpFromHere = new ArrayList<>(Collections.nCopies(nums.length, null));
        return checkJump(nums, 0);
    }
}
