package com.slabodchikov.challenges.leetcode.array;

import java.util.*;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/3sum">Problem 15</a>
 */
public class Problem15 {

    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            if (nums[i] > 0) {
                return result;
            }
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int j = i + 1, k = n - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                    while (j < k && nums[j] == nums[j - 1]) j++;
                } else if (sum < 0) j++;
                else k--;

            }
        }

        return result;
    }

    static void main() {
        IO.println(threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        IO.println(threeSum(new int[]{0, 0, 0}));

    }
}
