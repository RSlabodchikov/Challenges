package com.slabodchikov.challenges.leetcode.tree;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/diameter-of-binary-tree">Problem 543</a>
 */
public class Problem543 {

    public static int diameterOfBinaryTree(TreeNode root) {
        Pair<Integer, Integer> leftSubgraphDistance = treeDistance(root.left, 1);
        Pair<Integer, Integer> rightSubgraphDistance = treeDistance(root.right, 1);
        return Math.max(
                Math.max(leftSubgraphDistance.left + rightSubgraphDistance.left,
                        leftSubgraphDistance.right),
                rightSubgraphDistance.right);
    }

    private static Pair<Integer, Integer> treeDistance(TreeNode node, int currentDepth) {
        if (node == null) {
            return new Pair<>(currentDepth - 1, 0);
        }
        Pair<Integer, Integer> leftSubtreeDistance = treeDistance(node.left, currentDepth + 1);
        Pair<Integer, Integer> rightSubtreeDistance = treeDistance(node.right, currentDepth + 1);
        int maxSubtreeDepth = Math.max(
                leftSubtreeDistance.left,
                rightSubtreeDistance.left
        );
        int maxSubtreeDistance = Math.max(
                Math.max(
                        leftSubtreeDistance.right,
                        rightSubtreeDistance.right),
                leftSubtreeDistance.left + rightSubtreeDistance.left - 2 * currentDepth
        );

        return new Pair<>(maxSubtreeDepth, maxSubtreeDistance);
    }

    static void main() {
        IO.println(diameterOfBinaryTree(TreeNode.fromArray(new Integer[]{2, 1, 3})));

        IO.println(diameterOfBinaryTree(TreeNode.fromArray(new Integer[]{2, 1, 4, null, null, 3, 5})));

        IO.println(diameterOfBinaryTree(TreeNode.fromArray(new Integer[]{1, 2})));

        IO.println(diameterOfBinaryTree(TreeNode.fromArray(new Integer[]{1})));

        IO.println(diameterOfBinaryTree(TreeNode.fromArray(new Integer[]{4, -7, -3, null, null, -9, -3, 9, -7, -4, null, 6, null, -6, -6, null, null, 0, 6, 5, null, 9, null, null, -1, -4, null, null, null, -2})));
    }

    private record Pair<L, R>(L left, R right) {
    }

}
