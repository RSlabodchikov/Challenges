package com.slabodchikov.challenges.leetcode.heap;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.PriorityQueue;

public class MedianFinder {

    private final PriorityQueue<Integer> minHalf;
    private final PriorityQueue<Integer> maxHalf;

    public MedianFinder() {
        minHalf = new PriorityQueue<>();
        maxHalf = new PriorityQueue<>(Comparator.reverseOrder());
    }

    public void addNum(int num) {
        minHalf.offer(num);
        maxHalf.offer(minHalf.poll());
        if (maxHalf.size() > minHalf.size()) {
            minHalf.offer(maxHalf.poll());
        }
    }

    public double findMedian() {
        if (minHalf.size() > maxHalf.size()) {
            return minHalf.peek();
        } else {
            return (minHalf.peek() + maxHalf.peek()) / 2.0;
        }
    }
}
