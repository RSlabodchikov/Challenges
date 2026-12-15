package com.slabodchikov.challenges.leetcode.heap;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/merge-k-sorted-lists">Problem 23</a>
 */
public class Problem23 {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) {
            return null;
        }
        if (lists.length == 1) {
            return lists[0];
        }
        while (lists.length > 1) {
            ListNode[] temp = new ListNode[(lists.length + 1) / 2];
            for (int i = 0; i < lists.length; i += 2) {
                if (i == lists.length - 1) {
                    temp[i / 2] = lists[i];
                } else {
                    temp[i / 2] = mergeLists(lists[i], lists[i + 1]);
                }
            }
            lists = temp;
        }
        return lists[0];
    }

    public ListNode mergeLists(ListNode list1, ListNode list2) {
        if (list1 == null || list2 == null) {
            return list1 == null ? list2 : list1;
        }
        ListNode root = new ListNode();
        ListNode current = root;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        if (list1 == null) {
            current.next = list2;
        } else {
            current.next = list1;
        }
        return root.next;
    }

    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    static void main() {
        Problem23 problem23 = new Problem23();
        IO.println(toArray(problem23.mergeKLists(
                new ListNode[]{
                        fromArray(new int[]{1, 2, 7}),
                        fromArray(new int[]{4, 5, 6}),
                        fromArray(new int[]{})
                }
        )));
        IO.println(toArray(problem23.mergeKLists(
                new ListNode[]{
                        fromArray(new int[]{})
                }
        )));
        IO.println(toArray(problem23.mergeKLists(
                new ListNode[]{
                        fromArray(new int[]{}),
                        fromArray(new int[]{})
                }
        )));
    }

    private static List<Integer> toArray(ListNode listNode) {
        List<Integer> result = new ArrayList<>();
        while (listNode != null) {
            result.add(listNode.val);
            listNode = listNode.next;
        }
        return result;
    }

    private static ListNode fromArray(int[] array) {
        if (array.length == 0) {
            return null;
        }
        ListNode root = new ListNode(array[0]);
        ListNode current = root;
        for (int i = 1; i < array.length; i++) {
            current.next = new ListNode(array[i]);
            current = current.next;
        }

        return root;
    }
}
