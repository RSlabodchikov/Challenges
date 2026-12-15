package com.slabodchikov.challenges.leetcode.cache;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/time-based-key-value-store">Problem 981</a>
 */
public class Problem981 {

    static void main() {
        TimeMap timeMap = new TimeMap();
        timeMap.set("foo", "bar", 1);
        IO.println(timeMap.get("foo", 1));
    }
}
