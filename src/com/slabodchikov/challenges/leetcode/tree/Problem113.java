package com.slabodchikov.challenges.leetcode.tree;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/path-sum-ii">Problem 113</a>
 */
public class Problem113 {

    public static List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return Collections.emptyList();
        }
        List<List<Integer>> paths = new ArrayList<>();
        pathSumRecursive(root, targetSum, 0, new ArrayList<>(), paths);
        return paths;
    }

    private static void pathSumRecursive(TreeNode node, int targetSum, int currentSum, List<Integer> path, List<List<Integer>> paths) {
        if (node.left == null && node.right == null) {
            if (currentSum + node.val == targetSum) {
                path.add(node.val);
                paths.add(path);
            }
        } else {
            if (node.left != null) {
                List<Integer> nextPath = new ArrayList<>(path);
                nextPath.add(node.val);
                pathSumRecursive(node.left, targetSum, currentSum + node.val, nextPath, paths);
            }
            if (node.right != null) {
                List<Integer> nextPath = new ArrayList<>(path);
                nextPath.add(node.val);
                pathSumRecursive(node.right, targetSum, currentSum + node.val, nextPath, paths);
            }
        }
    }

    static void main() {
        IO.println(pathSum(
                TreeNode.fromArray(new Integer[]{5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1}),
                22
        ));
    }
}
