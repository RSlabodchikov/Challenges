package com.slabodchikov.challenges.leetcode.slidingwindow;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/longest-substring-without-repeating-characters">Problem 3</a>
 */
public class Problem3 {

    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        if (s.length() == 1) {
            return 1;
        }
        Map<Character, Boolean> presenceMap = new HashMap<>();
        LinkedList<Character> queue = new LinkedList<>();
        int maxLength = 0;
        for (char c : s.toCharArray()) {
            if (Boolean.TRUE == presenceMap.put(c, true)) {
                maxLength = Math.max(maxLength, queue.size());
                do {
                    char removed = queue.poll();
                    if (removed == c) {
                        break;
                    }
                    presenceMap.remove(removed);
                } while (true);
            }
            queue.addLast(c);

        }
        return Math.max(maxLength, queue.size());
    }

    static void main() {
        Problem3 problem3 = new Problem3();
        IO.println(problem3.lengthOfLongestSubstring("abca"));
        IO.println(problem3.lengthOfLongestSubstring("aaabbcca"));

    }
}
