package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// 169. Majority Element
class MajorityElementTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[] nums = {3,2,3};
        MajorityElement majorityElement = new MajorityElement();
        assertEquals(3, majorityElement.majorityElement(nums));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[] nums = {2,2,1,1,1,2,2};
        MajorityElement majorityElement = new MajorityElement();
        assertEquals(2, majorityElement.majorityElement(nums));
    }
}