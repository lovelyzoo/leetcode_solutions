package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {

    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] expected = {0,1};

        TwoSum twoSum = new TwoSum();

        assertTrue(Arrays.equals(expected, twoSum.twoSum(nums, target)));

    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[] nums = {3,2,4};
        int target = 6;
        int[] expected = {1,2};

        TwoSum twoSum = new TwoSum();

        assertTrue(Arrays.equals(expected, twoSum.twoSum(nums, target)));

    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        int[] nums = {3,3};
        int target = 6;
        int[] expected = {0,1};

        TwoSum twoSum = new TwoSum();

        assertTrue(Arrays.equals(expected, twoSum.twoSum(nums, target)));

    }

}