package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumIITest {

    @DisplayName("Sum does not use first number")
    @Test
    public void testNotFirstNumber() {
        TwoSumII twoSumII = new TwoSumII();
        int[] expected = {2, 4};
        int[] numbers = {2, 7, 11, 15};
        int target = 22;

        assertTrue(Arrays.equals(expected, twoSumII.twosum(numbers, target)));
    }

    @DisplayName("A number is repeated")
    @Test
    public void testNumberRepeated() {
        TwoSumII twoSumII = new TwoSumII();
        int[] expected = {2, 5};
        int[] numbers = {2, 7, 11, 11, 15};
        int target = 22;

        assertTrue(Arrays.equals(expected, twoSumII.twosum(numbers, target)));
    }

    @DisplayName("Target is sum of repeated numbers")
    @Test
    public void testTargetIsSumOfRepeated() {
        TwoSumII twoSumII = new TwoSumII();
        int[] expected = {2, 3};
        int[] numbers = {2, 11, 11, 15};
        int target = 22;

        assertTrue(Arrays.equals(expected, twoSumII.twosum(numbers, target)));
    }

    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        TwoSumII twoSumII = new TwoSumII();
        int[] expected = {1, 2};
        int[] numbers = {2, 7, 11, 15};
        int target = 9;

        assertTrue(Arrays.equals(expected, twoSumII.twosum(numbers, target)));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        TwoSumII twoSumII = new TwoSumII();
        int[] expected = {1, 3};
        int[] numbers = {2, 3, 4};
        int target = 6;

        assertTrue(Arrays.equals(expected, twoSumII.twosum(numbers, target)));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        TwoSumII twoSumII = new TwoSumII();
        int[] expected = {1, 2};
        int[] numbers = {-1, 0};
        int target = -1;

        assertTrue(Arrays.equals(expected, twoSumII.twosum(numbers, target)));
    }
}