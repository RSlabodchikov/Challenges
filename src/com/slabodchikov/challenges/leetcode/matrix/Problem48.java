package com.slabodchikov.challenges.leetcode.matrix;

import java.util.Arrays;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/rotate-image">Problem 48</a>
 */
public class Problem48 {

    public void rotate(int[][] matrix) {
        int n = matrix.length;
        if (n <= 1) {
            return;
        }
        for (int j = 0; j < n / 2; j++) {
            for (int i = j; i < n - 1 - j; i++) {
                int row = i;
                int column = j;
                int prev = matrix[row][column];
                for (int k = 0; k < 4; k++) {
                    int nextRow = column;
                    int nextColumn = n - row - 1;

                    int temp = matrix[nextRow][nextColumn];
                    matrix[nextRow][nextColumn] = prev;
                    prev = temp;

                    row = nextRow;
                    column = nextColumn;
                }
            }
        }
    }

    static void main() {
        Problem48 problem48 = new Problem48();
        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        problem48.rotate(matrix);
        IO.println(Arrays.deepToString(matrix));
        matrix = new int[][]{{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
        problem48.rotate(matrix);
        IO.println(Arrays.deepToString(matrix));
    }
}
