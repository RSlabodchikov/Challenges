package com.slabodchikov.challenges.leetcode.array;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/search-in-rotated-sorted-array">Problem 33</a>
 */
public class Problem33 {

    public static int search(int[] nums, int target) {
        int k = findRotationIndex(nums, 0, nums.length - 1);
        int start = 0;
        int end = nums.length - 1;
        while (start <= end) {
            int mid = (start + end + 1) / 2;
            int val = getByIndexRotated(nums, k, mid);
            int result = Integer.compare(target, val);
            if (result == 0) {
                return (mid + k) % nums.length;
            } else {
                if (result < 0) {
                    end = mid == end ? mid - 1 : mid;
                } else {
                    start = mid == end ? mid + 1 : mid;
                }
            }
        }

        return -1;
    }

    private static int getByIndexRotated(int[] nums, int k, int i) {
        int targetIndex = (i + k) % nums.length;
        return nums[targetIndex];
    }

    private static int findRotationIndex(int[] nums, int start, int end) {
        if (nums[end] >= nums[start]) {
            return 0;
        }
        while (start <= end) {
            int mid = (start + end + 1) / 2;
            if (mid == end) {
                return end;
            }
            if (nums[mid] < nums[mid - 1] && nums[mid] < nums[mid + 1]) {
                return mid;
            } else {
                if (nums[mid] > nums[start]) {
                    start = mid == start ? mid + 1 : mid;
                } else {
                    end = mid == start ? mid - 1 : mid;
                }
            }
        }
        return start + 1;
    }

    static void main() {
        IO.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
        IO.println(search(new int[]{1}, 1));
        IO.println(search(new int[]{1}, 2));
        IO.println(search(new int[]{1, 2, 3, 4, 0}, 4));
        IO.println(search(new int[]{1, 3}, 0));
        IO.println(search(new int[]{3, 1}, 0));
        IO.println(search(new int[]{3, 1}, 3));
    }
}
