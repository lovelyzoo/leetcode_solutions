package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestSequenceTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[] nums = {100,4,200,1,3,2};
        LongestSequence longestSequence = new LongestSequence();
        assertEquals(4, longestSequence.longestConsecutive(nums));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[] nums = {0,3,7,2,5,8,4,6,0,1};
        LongestSequence longestSequence = new LongestSequence();
        assertEquals(9, longestSequence.longestConsecutive(nums));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        int[] nums = {1, 0, 1, 2};
        LongestSequence longestSequence = new LongestSequence();
        assertEquals(3, longestSequence.longestConsecutive(nums));
    }

    @DisplayName("Failed Example")
    @Test
    public void testFailedExample() {
        int[] nums = {4,0,-4,-2,2,5,2,0,-8,-8,-8,-8,-1,7,4,5,5,-4,6,6,-3};
        LongestSequence longestSequence = new LongestSequence();
        assertEquals(5, longestSequence.longestConsecutive(nums));
    }

    @DisplayName("Empty")
    @Test
    public void testEmpty() {
        int[] nums = {};
        LongestSequence longestSequence = new LongestSequence();
        assertEquals(0, longestSequence.longestConsecutive(nums));
    }

    @DisplayName("Single entry")
    @Test
    public void testSingleEntry() {
        int[] nums = {1};
        LongestSequence longestSequence = new LongestSequence();
        assertEquals(1, longestSequence.longestConsecutive(nums));
    }

}