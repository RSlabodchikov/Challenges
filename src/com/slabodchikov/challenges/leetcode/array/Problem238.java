package com.slabodchikov.challenges.leetcode.array;

import java.util.Arrays;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/product-of-array-except-self">Problem 238</a>
 */
public class Problem238 {

    public static int[] productExceptSelf(int[] nums) {
        int zeroCount = 0;
        long product = 1L;
        for (int num : nums) {
            if (num == 0) {
                zeroCount++;
            } else {
                product *= num;
            }
        }
        if (zeroCount > 1) {
            return new int[nums.length];
        }
        for (int i = 0; i < nums.length; i++) {
            if (zeroCount != 0) {
                if (nums[i] == 0) {
                    nums[i] = (int) product;
                } else {
                    nums[i] = 0;
                }
            } else {
                nums[i] = (int) product / nums[i];
            }
        }

        return nums;
    }

    static void main() {
        IO.println(Arrays.toString(productExceptSelf(new int[]{1, 2, 3, 4})));
        IO.println(Arrays.toString(productExceptSelf(new int[]{-1, 1, 0, -3, 3})));
    }
}
