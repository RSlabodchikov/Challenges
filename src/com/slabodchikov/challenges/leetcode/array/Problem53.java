package com.slabodchikov.challenges.leetcode.array;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/maximum-subarray">Problem 53</a>
 */
public class Problem53 {

    public static int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        if (nums.length == 1) {
            return maxSum;
        }

        int i = 0;
        int n = nums.length;

        int currentSum = nums[i++];

        while (i < n) {
            if (currentSum <= 0) {
                currentSum = nums[i];
            } else {
                currentSum += nums[i];
            }
            maxSum = Math.max(currentSum, maxSum);
            i++;
        }

        return maxSum;
    }

    static void main() {
        IO.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        IO.println(maxSubArray(new int[]{1}));
        IO.println(maxSubArray(new int[]{5, 4, -1, 7, 8}));
        IO.println(maxSubArray(new int[]{-2, -1}));
        IO.println(maxSubArray(new int[]{-1}));
    }
}
