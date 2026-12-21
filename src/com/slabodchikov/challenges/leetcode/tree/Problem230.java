package com.slabodchikov.challenges.leetcode.tree;

import java.util.ArrayDeque;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/kth-smallest-element-in-a-bst/">Problem 230</a>
 */
public class Problem230 {

    public static int kthSmallest(TreeNode root, int k) {
        int currentIndex = 1;
        ArrayDeque<TreeNode> deque = new ArrayDeque<>();
        while (root != null || !deque.isEmpty()) {
            while (root != null) {
                deque.push(root);
                root = root.left;
            }
            root = deque.poll();
            if (currentIndex++ == k) {
                return root.val;
            }
            root = root.right;
        }

        return -1;
    }

    static void main() {
        IO.println(kthSmallest(TreeNode.fromArray(new Integer[]{2, 1, 3}), 1));

        IO.println(kthSmallest(TreeNode.fromArray(new Integer[]{2, 1, 4, null, null, 3, 5}), 3));
    }
}
