package com.slabodchikov.challenges.leetcode.parsing;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/text-justification">Problem 68</a>
 */
public class Problem68 {

    private static final char FILLER = '*';

    public List<String> fullJustify(String[] words, int maxWidth) {

        List<String> result = new ArrayList<>();
        int start = -1;
        int currentLength = 0;
        for (int i = 0; i < words.length; i++) {
            if (start == -1) {
                start = i;
                currentLength = words[i].length();
            } else {
                if ((currentLength + words[i].length()) <= (maxWidth - (i - start))) {
                    currentLength += words[i].length();
                } else {
                    result.add(buildString(start, i - 1, currentLength, words, maxWidth, false));
                    start = i;
                    currentLength = words[i].length();
                }
            }
        }
        result.add(buildString(start, words.length - 1, currentLength, words, maxWidth, true));

        return result;
    }

    public String buildString(int start, int end, int totalLength, String[] words, int maxWidth, boolean lastLine) {
        StringBuilder result = new StringBuilder(maxWidth);

        if (start == end) {
            String word = words[start];
            result.append(words[start]);
            result.repeat(FILLER, maxWidth - word.length());
        } else {
            int n, m;
            if (!lastLine) {
                n = (maxWidth - totalLength) / (end - start);
                m = (maxWidth - totalLength) % (end - start);
            } else {
                n = 1;
                m = 0;
            }
            for (int i = start; i <= end; i++) {
                if (i != end) {
                    result.append(words[i]);
                    result.repeat(FILLER, n);
                    if (m > 0) {
                        result.append(FILLER);
                        m--;
                    }
                } else {
                    result.append(words[i]);
                    if (lastLine) {
                        result.repeat(FILLER, maxWidth - result.length());
                    }
                }
            }
        }
        return result.toString();
    }

    static void main() {
        Problem68 problem68 = new Problem68();
        IO.println(problem68.fullJustify(
                new String[]{"This", "is", "an", "example", "of", "text", "justification."},
                16
        ));
        IO.println(problem68.fullJustify(
                new String[]{"What", "must", "be", "acknowledgment", "shall", "be"},
                16
        ));
        IO.println(problem68.fullJustify(
                new String[]{"Science", "is", "what", "we", "understand", "well", "enough", "to", "explain", "to", "a", "computer.", "Art", "is", "everything", "else", "we", "do"},
                20
        ));
    }
}
