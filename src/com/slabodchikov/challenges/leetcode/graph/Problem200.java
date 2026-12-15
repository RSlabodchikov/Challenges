package com.slabodchikov.challenges.leetcode.graph;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/number-of-islands">Problem 200</a>
 */
public class Problem200 {

    public int numIslands(char[][] grid) {
        int islandsCount = 0;
        int n = grid.length;
        int m = grid[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] != '0') {
                    islandsCount++;
                    markIsland(grid, n, m, i, j);
                }
            }
        }

        return islandsCount;
    }

    public void markIsland(char[][] grid, int n, int m, int i, int j) {
        if ((i < 0 || i == n) || (j < 0 || j == m)) {
            return;
        }
        if (grid[i][j] == '0') {
            return;
        }
        grid[i][j] = '0';

        markIsland(grid, n, m, i + 1, j);
        markIsland(grid, n, m, i - 1, j);

        markIsland(grid, n, m, i, j + 1);
        markIsland(grid, n, m, i, j - 1);
    }

    static void main() {
        Problem200 problem200 = new Problem200();
        IO.println(problem200.numIslands(
                new char[][]{{'1', '1', '1', '1', '0'}, {'1', '1', '0', '1', '0'}, {'1', '1', '0', '0', '0'}, {'0', '0', '0', '0', '0'}}
        ));
        IO.println(problem200.numIslands(
                new char[][]{{'1', '1', '0', '0', '0'}, {'1', '1', '0', '0', '0'}, {'0', '0', '1', '0', '0'}, {'0', '0', '0', '1', '1'}}
        ));
    }
}
