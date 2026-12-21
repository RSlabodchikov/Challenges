package com.slabodchikov.challenges.leetcode.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/subarray-sum-equals-k">Problem 560</a>
 */
public class Problem560 {

    public static int subarraySum(int[] nums, int k) {
        int subarraysCount = 0;

        for (int i = 0; i < nums.length; i++) {
            int currentSum = 0;
            for (int j = i; j < nums.length; j++) {
                currentSum += nums[j];
                if (currentSum == k) {
                    subarraysCount++;
                }
            }
        }

        return subarraysCount;
    }

    public static int subarraySumOptimized(int[] nums, int k) {
        int subarraysCount = 0;

        int n = nums.length;
        Map<Integer, Integer> prefixesMap = new HashMap<>();
        prefixesMap.put(0, 1); // in case nums[i] == k
        int currentSum = 0;
        for (int num : nums) {
            currentSum += num;
            subarraysCount += prefixesMap.getOrDefault(currentSum - k, 0);

            prefixesMap.put(currentSum, prefixesMap.getOrDefault(currentSum, 0) + 1);
        }

        return subarraysCount;
    }

    static void main() {
        IO.println(subarraySumOptimized(new int[]{1, 1, 1}, 2));
        IO.println(subarraySumOptimized(new int[]{1, 2, 3}, 3));
        IO.println(subarraySumOptimized(new int[]{1, 1, 1}, 5));
    }
}
