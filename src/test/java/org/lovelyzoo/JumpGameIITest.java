package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JumpGameIITest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        JumpGameII jumpGameII = new JumpGameII();
        int[] nums = {2,3,1,1,4};

        assertEquals(2, jumpGameII.jump(nums));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        JumpGameII jumpGameII = new JumpGameII();
        int[] nums = {2,3,0,1,4};

        assertEquals(2, jumpGameII.jump(nums));
    }

    @DisplayName("My example")
    @Test
    public void testMyExample() {
        JumpGameII jumpGameII = new JumpGameII();
        int[] nums = {2,5,1,1,1,2,0,1,8};

        assertEquals(4, jumpGameII.jump(nums));
    }
}