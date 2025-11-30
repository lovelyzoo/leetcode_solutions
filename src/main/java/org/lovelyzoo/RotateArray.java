package org.lovelyzoo;

// 189. Rotate Array
public class RotateArray {
    public void rotate(int[] nums, int k) {
        int[] result = new int[nums.length];

        k = k % nums.length;

        int pivotPoint = nums.length - k;
        if (k >= 0) System.arraycopy(nums, pivotPoint, result, 0, k);

        if (pivotPoint >= 0) System.arraycopy(nums, 0, result, k, pivotPoint);

        System.arraycopy(result, 0, nums, 0, nums.length);
    }
}
