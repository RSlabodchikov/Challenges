package com.slabodchikov.challenges.leetcode.parsing;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/number-of-recent-calls">Problem 933</a>
 */
public class Problem933 {

    static void main() {
        RecentCounter recentCounter = new RecentCounter();
        IO.println(recentCounter.ping(1));
        IO.println(recentCounter.ping(100));
        IO.println(recentCounter.ping(3001));
        IO.println(recentCounter.ping(3002));

    }
}
