package com.slabodchikov.challenges.leetcode.cache;

import java.util.*;

public class TimeMap {

    private final Map<String, TreeMap<Integer, String>> values;

    private static final String DEFAULT_VALUE = "";

    public TimeMap() {
        values = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        TreeMap<Integer, String> tree = values.computeIfAbsent(key, _ -> new TreeMap<>());
        tree.put(timestamp, value);

    }

    public String get(String key, int timestamp) {
        TreeMap<Integer, String> map = values.get(key);
        if (map == null) {
            return DEFAULT_VALUE;
        }
        Map.Entry<Integer, String> entry = map.floorEntry(timestamp);
        if (entry == null) {
            return DEFAULT_VALUE;
        }
        return entry.getValue();
    }
}
