package com.slabodchikov.challenges.leetcode.cache;

import java.util.*;

public class LFUCache {

    private final Map<Integer, CacheEntry> cache;

    private final Map<Integer, LinkedHashSet<Integer>> usageMap;
    private int minUsage = 1;
    private final Integer capacity;

    private static final Integer NOT_PRESENTED_ENTRY_VALUE = -1;

    public LFUCache(int capacity) {
        this.cache = new HashMap<>(capacity, 1.0F);
        this.capacity = capacity;
        this.usageMap = new HashMap<>();
    }

    public int get(int key) {
        CacheEntry entry = cache.get(key);
        if (entry == null) {
            return NOT_PRESENTED_ENTRY_VALUE;
        }
        updateUsage(key, entry);
        return entry.value;
    }

    public void put(int key, int value) {
        CacheEntry entry = cache.get(key);
        if (entry != null) {
            entry.value = value;
            updateUsage(key, entry);
        } else {
            if (cache.size() == capacity) {
                int removedElementKey = usageMap.get(minUsage).removeFirst();
                cache.remove(removedElementKey);
            }
            insertEntry(key, value);

        }

    }

    private void insertEntry(int key, int value) {
        cache.put(key, new CacheEntry(value));
        LinkedHashSet<Integer> usages = usageMap.computeIfAbsent(1, _ -> new LinkedHashSet<>());
        minUsage = 1;
        usages.addLast(key);
    }

    private void updateUsage(int key, CacheEntry entry) {
        LinkedHashSet<Integer> usages = usageMap.get(entry.usage);
        usages.remove(key);
        if (usages.isEmpty()) {
            usageMap.remove(entry.usage);
            if (entry.usage == minUsage) {
                minUsage++;
            }
        }
        entry.usage++;
        LinkedHashSet<Integer> newUsage = usageMap.computeIfAbsent(entry.usage, _ -> new LinkedHashSet<>());
        newUsage.addLast(key);
    }

    private static final class CacheEntry {
        private int value;
        private int usage;

        CacheEntry(int value) {
            this.value = value;
            this.usage = 1;
        }
    }
}
