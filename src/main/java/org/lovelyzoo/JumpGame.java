package org.lovelyzoo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 55. Jump Game
 */
public class JumpGame {
    public boolean canJump(int[] nums) {
        //List<Integer> numsList = Arrays.stream(nums).boxed().collect(Collectors.toUnmodifiableList());
        List<Boolean> canJumpFromHere = new ArrayList<>(Collections.nCopies(nums.length, false));
        canJumpFromHere.set(canJumpFromHere.size() - 1, true);

        for( int i = canJumpFromHere.size() - 2; i >= 0; i--) {
            for(int j = 1; j <= nums[i]; j++) {
                int currentJump = i + j;
                if (currentJump >= canJumpFromHere.size() || canJumpFromHere.get(currentJump)) {
                    canJumpFromHere.set(i, true);
                    break;
                }
            }
        }

        return canJumpFromHere.get(0);
    }
}
