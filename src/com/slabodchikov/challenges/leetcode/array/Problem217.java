package com.slabodchikov.challenges.leetcode.array;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/contains-duplicate/">Problem 217</a>
 */
public class Problem217 {

    public boolean containsDuplicate(int[] nums) {
        Map<Integer, Boolean> cache = new HashMap<>();
        for (int num : nums) {
            if (Boolean.TRUE.equals(cache.put(num, true))) {
                return true;
            }
        }

        return false;
    }


}
