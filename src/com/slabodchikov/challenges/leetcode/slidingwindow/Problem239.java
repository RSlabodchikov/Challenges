package com.slabodchikov.challenges.leetcode.slidingwindow;

import java.util.*;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/sliding-window-maximum">Problem 239</a>
 */
public class Problem239 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums.length == 1 || k == 1) {
            return nums;
        }
        int[] maxElements = new int[nums.length - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && nums[deque.getLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i - k + 1 >= 0) {
                maxElements[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return maxElements;
    }

    static void main() {
        Problem239 problem239 = new Problem239();
        IO.println(Arrays.toString(problem239.maxSlidingWindow(
                new int[]{3, 4, -1, -3, 5, 3, 6, 7},
                2
        )));
    }

    private record Pair(int index, int value) {
    }
}
