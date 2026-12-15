package com.slabodchikov.challenges.leetcode.heap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/top-k-frequent-elements">Problem 347</a>
 */
public class Problem347 {

    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        AtomicInteger i = new AtomicInteger(0);
        Map<Integer, Integer> frequenceMap = new HashMap<>();
        for (int num : nums) {
            frequenceMap.compute(num, (_, val) -> val == null ? 1 : val + 1);
        }
        frequenceMap.entrySet()
                .stream()
                .sorted((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()))
                .limit(k)
                .forEach(e -> {
                    result[i.getAndIncrement()] = e.getKey();
                });
        return result;
    }

    static void main() {
        Problem347 problem347 = new Problem347();
        IO.println(Arrays.toString(problem347.topKFrequent(
                new int[]{1, 1, 1, 2, 2, 3},
                2
        )));
        IO.println(Arrays.toString(problem347.topKFrequent(
                new int[]{1},
                1
        )));
        IO.println(Arrays.toString(problem347.topKFrequent(
                new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2},
                2
        )));
    }
}
