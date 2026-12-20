package com.slabodchikov.challenges.leetcode.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/validate-binary-search-tree/">Problem 98</a>
 */
public class Problem98 {

    public static boolean isValidBST(TreeNode root) {

        return validateNonRecursive(root);
    }

    private static boolean validateNonRecursive(TreeNode root) {

        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        int prevValue = 0;
        boolean init = false;
        while (root != null || !queue.isEmpty()) {
            while (root != null) {
                queue.addFirst(root);
                root = root.left;
            }
            root = queue.removeFirst();
            if (init && root.val <= prevValue) {
                return false;
            }
            init = true;
            prevValue = root.val;
            root = root.right;
        }
        return true;
    }

    private static void printBST(TreeNode root) {
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        while (root != null || !queue.isEmpty()) {
            while (root != null) {
                queue.addFirst(root);
                root = root.left;
            }
            root = queue.removeFirst();
            IO.println(root.val);
            root = root.right;
        }
    }

    private static boolean validateRecursive(TreeNode node, List<Integer> values) {
        if (node != null) {
            if (!validateRecursive(node.left, values)) {
                return false;
            }
            if (!values.isEmpty() && node.val <= values.getLast()) {
                return false;
            }
            values.add(node.val);
            return validateRecursive(node.right, values);
        } else {
            return true;
        }
    }

    static void main() {
        IO.println(isValidBST(TreeNode.fromArray(new Integer[]{2, 1, 3})));

        IO.println(isValidBST(TreeNode.fromArray(new Integer[]{2, 1, 4, null, null, 3, 5})));
    }

    private record Pair<L, R>(L left, R right) {
    }
}
