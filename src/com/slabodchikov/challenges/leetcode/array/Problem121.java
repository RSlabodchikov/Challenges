package com.slabodchikov.challenges.leetcode.array;


/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/best-time-to-buy-and-sell-stock">Problem 121</a>
 */
public class Problem121 {

    public static int maxProfit(int[] prices) {
        int buyPrice = prices[0];
        int profit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (buyPrice > prices[i]) {
                buyPrice = prices[i];
            }
            profit = Math.max(profit, prices[i] - buyPrice);
        }

        return profit;
    }

    static void main() {
        IO.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
        IO.println(maxProfit(new int[]{7, 6, 4, 3, 1}));
        IO.println(maxProfit(new int[]{3, 2, 6, 5, 0, 3}));
        IO.println(maxProfit(new int[]{2, 1, 2, 1, 0, 1, 2}));
    }
}
