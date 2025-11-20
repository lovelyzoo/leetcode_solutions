package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KthLargestTest {

    @DisplayName("Test example 1")
    @Test()
    public void testExample1() {
        int[] nums = {3,2,1,5,6,4};
        int k = 2;

        KthLargest kthLargest = new KthLargest();
        assertEquals(5, kthLargest.findKthLargest(nums, k));
    }



    @DisplayName("Test example 2")
    @Test()
    public void testExample2() {
        int[] nums = {3,2,3,1,2,4,5,5,6};
        int k = 4;

        KthLargest kthLargest = new KthLargest();
        assertEquals(4, kthLargest.findKthLargest(nums, k));
    }

}