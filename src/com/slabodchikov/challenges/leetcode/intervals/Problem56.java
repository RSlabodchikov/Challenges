package com.slabodchikov.challenges.leetcode.intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/merge-intervals">Problem 56</a>
 */
public class Problem56 {

    public int[][] merge(int[][] intervals) {
        Comparator<int[]> intervalComparator = (i1, i2) -> {
            if (i1[0] < i2[0]) {
                return -1;
            } else if (i1[0] == i2[0]) {
                return i1[1] - i2[1];
            } else return 1;
        };

        Arrays.sort(intervals, intervalComparator);
        int[] currentInterval = intervals[0];
        int k = 0;
        for (int i = 1; i < intervals.length; i++) {
            if (currentInterval[1] >= intervals[i][0]) {
                currentInterval[1] = Math.max(currentInterval[1], intervals[i][1]);
            } else {
                intervals[k] = currentInterval;
                k++;
                currentInterval = intervals[i];
            }
            if (i == intervals.length - 1) {
                intervals[k] = currentInterval;
            }
        }
        return Arrays.copyOf(intervals, k + 1);
    }

    static void main() {
        Problem56 problem56 = new Problem56();
        IO.println(Arrays.deepToString(problem56.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}})));
        IO.println(Arrays.deepToString(problem56.merge(new int[][]{{1, 4}, {4, 5}})));
        IO.println(Arrays.deepToString(problem56.merge(new int[][]{{4, 7}, {1, 4}})));
    }
}
