package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CombinationsTest {

    private boolean isListPresent(List<List<Integer>> container, List<Integer> candidate) {
        for(List<Integer> containerMember : container) {
            if (containerMember.size() == candidate.size() && containerMember.containsAll(candidate)) {
                return true;
            }
        }

        return false;
    }

    @DisplayName("Example 1")
    @Test
    public void testExample1 () {
        Combinations combinations = new Combinations();
        List<List<Integer>> result = combinations.combine(4, 2);

        assertEquals(6, result.size());
        assertTrue(isListPresent(result, Arrays.asList(1, 2)));
        assertTrue(isListPresent(result, Arrays.asList(1, 3)));
        assertTrue(isListPresent(result, Arrays.asList(1, 4)));
        assertTrue(isListPresent(result, Arrays.asList(2, 3)));
        assertTrue(isListPresent(result, Arrays.asList(2, 4)));
        assertTrue(isListPresent(result, Arrays.asList(3, 4)));
    }



    @DisplayName("Example 2")
    @Test
    public void testExample2 () {
        Combinations combinations = new Combinations();
        List<List<Integer>> result = combinations.combine(1, 1);

        assertEquals(1, result.size());
        assertTrue(isListPresent(result, Arrays.asList(1)));
    }

}