package org.lovelyzoo;

import java.util.Collections;
import java.util.PriorityQueue;

public class KthLargest {
    PriorityQueue<Integer> maxheap;

    public int findKthLargest(int[] nums, int k) {
        maxheap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num: nums) {
            maxheap.add(num);
        }

        int returnValue = 0;
        for(int i = 0; i < k; i++) {
            returnValue = maxheap.remove();
        }

        return returnValue;
    }
}
