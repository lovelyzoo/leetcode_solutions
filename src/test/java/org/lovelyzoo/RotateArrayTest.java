package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class RotateArrayTest {

    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[] nums = {1,2,3,4,5,6,7};
        int k = 3;
        int[] expected = {5,6,7,1,2,3,4};

        RotateArray rotateArray = new RotateArray();
        rotateArray.rotate(nums, k);
        assertArrayEquals(expected, nums);
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[] nums = {-1,-100,3,99};
        int k = 2;
        int[] expected = {3,99,-1,-100};

        RotateArray rotateArray = new RotateArray();
        rotateArray.rotate(nums, k);
        assertArrayEquals(expected, nums);
    }

    @DisplayName("Failure 1")
    @Test
    public void testFailure1() {
        int[] nums = {-1};
        int k = 2;
        int[] expected = {-1};

        RotateArray rotateArray = new RotateArray();
        rotateArray.rotate(nums, k);
        assertArrayEquals(expected, nums);
    }

}