package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ThreeSumTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[] nums = {-1,0,1,2,-1,-4};

        HashSet<List<Integer>> expected = new HashSet<>();
        expected.add(List.of(-1, -1, 2));
        expected.add(List.of(-1,  0, 1));

        ThreeSum threeSum = new ThreeSum();
        List<List<Integer>> result = threeSum.threeSum(nums);
        assertEquals(expected, new HashSet<>(result));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[] nums = {0,1,1};

        HashSet<List<Integer>> expected = new HashSet<>();

        ThreeSum threeSum = new ThreeSum();
        List<List<Integer>> result = threeSum.threeSum(nums);
        assertEquals(expected, new HashSet<>(result));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        int[] nums = {0,0,0};

        HashSet<List<Integer>> expected = new HashSet<>();
        expected.add(List.of(0, 0, 0));

        ThreeSum threeSum = new ThreeSum();
        List<List<Integer>> result = threeSum.threeSum(nums);
        assertEquals(expected, new HashSet<>(result));
    }

    @DisplayName("Failure 1")
    @Test
    public void testFailure1() {
        int[] nums = {0,0,0, 0};

        HashSet<List<Integer>> expected = new HashSet<>();
        expected.add(List.of(0, 0, 0));

        ThreeSum threeSum = new ThreeSum();
        List<List<Integer>> result = threeSum.threeSum(nums);
        assertEquals(expected, new HashSet<>(result));
        assertEquals(expected.size(), result.size());
    }

    @DisplayName("Failure 2")
    @Test
    public void testFailure2() {
        int[] nums = {-100,-70,-60,110,120,130,160};

        HashSet<List<Integer>> expected = new HashSet<>();
        expected.add(List.of(-100,-60,160));
        expected.add(List.of(-70,-60,130));

        ThreeSum threeSum = new ThreeSum();
        List<List<Integer>> result = threeSum.threeSum(nums);
        assertEquals(expected, new HashSet<>(result));
        assertEquals(expected.size(), result.size());
    }

}