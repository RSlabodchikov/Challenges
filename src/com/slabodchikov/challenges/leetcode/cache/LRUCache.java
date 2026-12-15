package com.slabodchikov.challenges.leetcode.cache;

import java.util.*;

public class LRUCache {

    private final Map<Integer, CacheEntry> cache;
    private final Deque<TtlEntry> ttl;
    private final Integer capacity;
    private int count = 0;

    private static final Integer NOT_PRESENTED_ENTRY_VALUE = -1;

    public LRUCache(int capacity) {
        this.cache = new HashMap<>(capacity, 1.0F);
        this.capacity = capacity;
        this.ttl = new ArrayDeque<>();
    }

    public int get(int key) {
        final CacheEntry entry = cache.get(key);
        if (entry == null) {
            return NOT_PRESENTED_ENTRY_VALUE;
        }
        addNewEntry(key, entry.value);
        return entry.value;
    }

    public void put(int key, int value) {
        if (cache.size() == capacity && cache.get(key) == null) {
            removeLast();
        }
        addNewEntry(key, value);
    }


    private void removeLast() {
        do {
            TtlEntry removed = ttl.removeLast();
            CacheEntry entry = cache.get(removed.key);
            if (entry != null && entry.serial == removed.serial) {
                cache.remove(removed.key);
                return;
            }
        } while (true);
    }

    private void addNewEntry(int key, int value) {
        int serial = count++;
        if (count == Integer.MAX_VALUE) {
            count = 0;
        }
        cache.put(key, new CacheEntry(serial, value));
        ttl.push(new TtlEntry(serial, key));
    }

    private record CacheEntry(int serial, int value) {
    }

    private record TtlEntry(int serial, int key) {
    }
}
