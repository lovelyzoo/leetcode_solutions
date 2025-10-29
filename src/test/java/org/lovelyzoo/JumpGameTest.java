package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JumpGameTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {

        JumpGame jumpGame = new JumpGame();
        int[] nums = {2, 3, 1, 1, 4};
        assertTrue(jumpGame.canJump(nums));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {

        JumpGame jumpGame = new JumpGame();
        int[] nums = {3, 2, 1, 0, 4};
        assertFalse(jumpGame.canJump(nums));
    }

}