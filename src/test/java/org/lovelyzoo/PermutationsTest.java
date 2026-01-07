package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PermutationsTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[] nums = {1,2,3};
        List<List<Integer>> expected = new ArrayList<>();
        expected.add(List.of(1,2,3));
        expected.add(List.of(1,3,2));
        expected.add(List.of(2,1,3));
        expected.add(List.of(2,3,1));
        expected.add(List.of(3,1,2));
        expected.add(List.of(3,2,1));

        Permutations permutations = new Permutations();
        List<List<Integer>> actual = permutations.permute(nums);

        assertEquals(expected.size(), actual.size());
        assertTrue(actual.containsAll(expected));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[] nums = {0, 1};
        List<List<Integer>> expected = new ArrayList<>();
        expected.add(List.of(0, 1));
        expected.add(List.of(1, 0));

        Permutations permutations = new Permutations();
        List<List<Integer>> actual = permutations.permute(nums);

        assertEquals(expected.size(), actual.size());
        assertTrue(actual.containsAll(expected));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        int[] nums = {1};
        List<List<Integer>> expected = new ArrayList<>();
        expected.add(List.of(1));

        Permutations permutations = new Permutations();
        List<List<Integer>> actual = permutations.permute(nums);

        assertEquals(expected.size(), actual.size());
        assertTrue(actual.containsAll(expected));
    }
}