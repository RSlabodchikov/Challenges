package com.slabodchikov.challenges.leetcode.parsing;

import java.util.ArrayDeque;
import java.util.Deque;

public class RecentCounter {

    private final Deque<Integer> requests;

    public RecentCounter() {
        requests = new ArrayDeque<>();
    }

    public int ping(int t) {
        while (!requests.isEmpty() && (t - requests.peek() > 3000)) {
            requests.removeFirst();
        }
        requests.addLast(t);

        return requests.size();
    }
}
