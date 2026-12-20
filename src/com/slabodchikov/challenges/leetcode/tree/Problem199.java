package com.slabodchikov.challenges.leetcode.tree;


import java.util.*;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/binary-tree-right-side-view/">Problem 199</a>
 */
public class Problem199 {

    static void main() {
        Integer[] vals = new Integer[]{1, 2};
        System.out.println(rightSideView(TreeNode.fromArray(vals)));
    }

    public static List<Integer> rightSideView(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }
        List<Integer> result = new ArrayList<>();
        Deque<Pair<TreeNode, Integer>> nodesQueue = new ArrayDeque<>();
        nodesQueue.add(new Pair<>(root, 0));
        int currentDepth = -1;
        while (!nodesQueue.isEmpty()) {
            var current = nodesQueue.poll();
            if (current.right > currentDepth) {
                currentDepth++;
                result.add(current.left.val);
            } else {
                result.set(currentDepth, current.left.val);
            }

            if (current.left.left != null) {
                nodesQueue.add(new Pair<>(current.left.left, current.right + 1));
            }
            if (current.left.right != null) {
                nodesQueue.add(new Pair<>(current.left.right, current.right + 1));
            }
        }

        return result;
    }

    private record Pair<L, R>(L left, R right) {
    }
}
