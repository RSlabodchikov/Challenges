package com.slabodchikov.challenges.leetcode.tree;

import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Stack;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/kth-smallest-element-in-a-bst/">Problem 230</a>
 */
public class Problem297 {

    private static final String NULL_VALUE_PLACEHOLDER = "_";
    private static final char NULL_PLACEHOLDER = '_';
    private static final String VALUES_SEPARATOR = ":";

    // Encodes a tree to a single string.
    public static String serialize(TreeNode root) {
        if (root == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        Stack<TreeNode> deque = new Stack<>();
        deque.push(root);
        while (!deque.isEmpty()) {
            TreeNode current = deque.removeFirst();
            if (current == null) {
                builder.append(NULL_VALUE_PLACEHOLDER);
                builder.append(VALUES_SEPARATOR);
            } else {
                builder.append(current.val);
                deque.push(current.left);
                deque.push(current.right);
                builder.append(VALUES_SEPARATOR);
            }

        }
        return builder.toString();
    }

    public static String serializeImproved(TreeNode root) {
        if (root == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        Stack<TreeNode> deque = new Stack<>();
        deque.push(root);
        while (!deque.isEmpty()) {
            TreeNode current = deque.removeFirst();
            if (current == null) {
                builder.append(NULL_PLACEHOLDER);
            } else {
                builder.append(new String(intToBytes(current.val), StandardCharsets.ISO_8859_1));
                deque.push(current.left);
                deque.push(current.right);
            }

        }
        return builder.toString();
    }

    // Decodes your encoded data to tree.
    public static TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        String[] tokens = data.split(VALUES_SEPARATOR);
        TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));
        ArrayDeque<TreeNode> deque = new ArrayDeque<>();
        deque.push(root);
        for (int i = 1; i < tokens.length; i += 2) {
            TreeNode current = deque.poll();
            if (NULL_VALUE_PLACEHOLDER.equals(tokens[i])) {
                current.left = null;
            } else {
                current.left = new TreeNode(Integer.parseInt(tokens[i]));
                deque.addLast(current.left);
            }
            if (i != tokens.length - 1) {
                if (NULL_VALUE_PLACEHOLDER.equals(tokens[i + 1])) {
                    current.right = null;
                } else {
                    current.right = new TreeNode(Integer.parseInt(tokens[i + 1]));
                    deque.addLast(current.right);
                }
            }
        }
        return root;
    }

    public static TreeNode deserializeImproved(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        byte[] bytes = data.getBytes(StandardCharsets.ISO_8859_1);
        TreeNode root = new TreeNode(intFromBytes(bytes, 0));
        ArrayDeque<TreeNode> deque = new ArrayDeque<>();
        deque.push(root);
        for (int i = 4; i < bytes.length; ) {
            TreeNode current = deque.poll();

            if (NULL_PLACEHOLDER == bytes[i]) {
                current.left = null;
                i++;
            } else {
                current.left = new TreeNode(intFromBytes(bytes, i));
                deque.addLast(current.left);
                i += 4;
            }
            if (i < bytes.length) {
                if (NULL_PLACEHOLDER == bytes[i]) {
                    current.right = null;
                    i++;
                } else {
                    current.right = new TreeNode(intFromBytes(bytes, i));
                    deque.addLast(current.right);
                    i += 4;
                }
            }
        }
        return root;
    }

    private static byte[] intToBytes(int value) {
        return new byte[]{
                (byte) ((value >>> 24) & 0xFF),
                (byte) ((value >>> 16) & 0xFF),
                (byte) ((value >>> 8) & 0xFF),
                (byte) ((value) & 0xFF)
        };
    }

    private static int intFromBytes(byte[] bytes, int start) {
        return ((bytes[start] & 0xFF) << 24) |
                ((bytes[start + 1] & 0xFF) << 16) |
                ((bytes[start + 2] & 0xFF) << 8) |
                ((bytes[start + 3] & 0xFF));
    }

    static void main() {
        TreeNode root = TreeNode.fromArray(new Integer[]{-1, 2, 3, null, null, 4, 5});
        String serialized = serializeImproved(root);
        IO.println(serialized);
        TreeNode deserializedRoot = deserializeImproved(serialized);
        IO.println(deserializedRoot.toArray());
    }
}
