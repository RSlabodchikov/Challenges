package com.slabodchikov.challenges.leetcode.heap;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/find-median-from-data-stream">Problem 295</a>
 */
public class Problem295 {

    static void main() {
        MedianFinder medianFinder = new MedianFinder();
        medianFinder.addNum(6);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(10);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(2);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(6);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(5);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(0);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(6);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(3);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(1);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(0);
        IO.println(medianFinder.findMedian());
        medianFinder.addNum(0);
        IO.println(medianFinder.findMedian());
    }
}
