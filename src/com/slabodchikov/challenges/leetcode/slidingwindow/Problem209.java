package com.slabodchikov.challenges.leetcode.slidingwindow;

import com.slabodchikov.challenges.leetcode.graph.Problem200;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/minimum-size-subarray-sum">Problem 209</a>
 */
public class Problem209 {

    public int minSubArrayLen(int target, int[] nums) {
        if (nums[0] >= target) {
            return 1;
        }
        int currentSum = nums[0];
        int j = 1;
        int minLen = Integer.MAX_VALUE;

        for (int i = 0; j <= nums.length; i++) {
            while (currentSum < target && j < nums.length) {
                currentSum += nums[j++];
            }
            if (currentSum >= target) {
                minLen = Math.min(minLen, j - i);
                if (minLen == 1) {
                    return 1;
                }
            } else {
                return minLen == Integer.MAX_VALUE ? 0 : minLen;
            }
            currentSum -= nums[i];
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    static void main() {
        Problem209 problem209 = new Problem209();
        IO.println(problem209.minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}));
        IO.println(problem209.minSubArrayLen(4, new int[]{1, 4, 4}));
        IO.println(problem209.minSubArrayLen(11, new int[]{1, 1, 1, 1, 1, 1, 1, 1}));
    }
}
