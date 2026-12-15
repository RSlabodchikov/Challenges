package com.slabodchikov.challenges.leetcode.cache;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/lfu-cache">Problem 460</a>
 */
public class Problem460 {

    static void main() {
        LFUCache lfuCache = new LFUCache(2);
        lfuCache.put(1, 1);
        lfuCache.put(2, 2);
        IO.println(lfuCache.get(1));
        lfuCache.put(3, 3);
        IO.println(lfuCache.get(2));
        IO.println(lfuCache.get(3));
        lfuCache.put(4, 4);
        IO.println(lfuCache.get(1));
        IO.println(lfuCache.get(3));
        IO.println(lfuCache.get(4));
    }
}
