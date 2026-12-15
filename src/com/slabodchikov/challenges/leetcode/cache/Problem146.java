package com.slabodchikov.challenges.leetcode.cache;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/lru-cache/">Problem 146</a>
 */
public class Problem146 {

    static void main() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        IO.println(cache.get(1));
        cache.put(3, 3);
        IO.println(cache.get(2));
        cache.put(4, 4);
        IO.println(cache.get(1));
        IO.println(cache.get(3));
        IO.println(cache.get(4));
    }
}
