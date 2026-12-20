package com.slabodchikov.challenges.leetcode.tree;

import java.util.*;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/binary-tree-right-side-view">Problem 102</a>
 */
public class Problem102 {

    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }
        List<List<Integer>> levels = new ArrayList<>();
        Deque<Pair<TreeNode, Integer>> nodesQueue = new ArrayDeque<>();
        nodesQueue.add(new Pair<>(root, 0));
        int currentLevelDepth = 0;
        List<Integer> currentLevel = new ArrayList<>();
        levels.add(currentLevel);
        while (!nodesQueue.isEmpty()) {
            Pair<TreeNode, Integer> currentNode = nodesQueue.poll();
            if (currentLevelDepth != currentNode.right) {
                currentLevelDepth++;
                currentLevel = new ArrayList<>();
                levels.add(currentLevel);
            }
            currentLevel.add(currentNode.left.val);
            if (currentNode.left.left != null) {
                nodesQueue.addLast(new Pair<>(currentNode.left.left, currentNode.right + 1));
            }
            if (currentNode.left.right != null) {
                nodesQueue.addLast(new Pair<>(currentNode.left.right, currentNode.right + 1));
            }
        }

        return levels;
    }

    private record Pair<L, R>(L left, R right) {
    }
}
