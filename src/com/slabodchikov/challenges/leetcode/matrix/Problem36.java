package com.slabodchikov.challenges.leetcode.matrix;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/valid-sudoku">Problem 36</a>
 */
public class Problem36 {

    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        AtomicBoolean isValid = new AtomicBoolean(true);
        boolean[][] rows = new boolean[n][n];
        boolean[][] columns = new boolean[n][n];
        boolean[][] boxes = new boolean[n][n];

        for (int i = 0; i < n && isValid.get(); i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                int val = board[i][j] - '1';
                if (rows[i][val]) {
                    isValid.set(false);
                } else {
                    rows[i][val] = true;
                }
                if (columns[j][val]) {
                    isValid.set(false);

                } else {
                    columns[j][val] = true;
                }
                int boxNumber = ((i / 3) * 3) + j / 3;
                if (boxes[boxNumber][val]) {
                    isValid.set(false);
                } else {
                    boxes[boxNumber][val] = true;
                }
            }
        }

        return isValid.get();
    }

    static void main() {
        Problem36 problem36 = new Problem36();
        IO.println(problem36.isValidSudoku(
                new char[][]{{'5', '3', '.', '.', '7', '.', '.', '.', '.'}, {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, {'.', '.', '.', '.', '8', '.', '.', '7', '9'}}
        ));
        IO.println(problem36.isValidSudoku(
                new char[][]{{'8', '3', '.', '.', '7', '.', '.', '.', '.'}, {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, {'.', '.', '.', '.', '8', '.', '.', '7', '9'}}
        ));
    }
}
