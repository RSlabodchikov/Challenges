package com.slabodchikov.challenges.leetcode.intervals;

import java.util.Arrays;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/insert-interval/description/">Problem 57</a>
 */
public class Problem57 {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int[][] resultIntervals = new int[intervals.length + 1][2];
        int k = 0;
        int i = 0;
        while (i < intervals.length && intervals[i][1] < newInterval[0]) {
            resultIntervals[k++] = intervals[i++];
        }
        while (i < intervals.length && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        resultIntervals[k++] = newInterval;
        while (i < intervals.length) {
            resultIntervals[k++] = intervals[i++];
        }
        return Arrays.copyOf(resultIntervals, k);
    }

    static void main() {
        Problem57 problem57 = new Problem57();
        IO.println(Arrays.deepToString(problem57.insert(
                new int[][]{{1, 3}, {4, 5}, {6, 9}},
                new int[]{2, 5}
        )));
        IO.println(Arrays.deepToString(problem57.insert(
                new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}},
                new int[]{4, 8}
        )));
        IO.println(Arrays.deepToString(problem57.insert(
                new int[][]{{3, 5}, {12, 15}},
                new int[]{6, 6}
        )));
    }
}
