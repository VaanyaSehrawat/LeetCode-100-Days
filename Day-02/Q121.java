/*
Day 2 – 100 Days of LeetCode

Q121: Best Time to Buy and Sell Stock
LeetCode Problem: 121
Difficulty: Easy
Topic: Array, Greedy

Approach:
- Initialize minPrice with the maximum possible value.
- Initialize maxProfit as 0.
- Traverse the prices array.
- Update minPrice whenever a lower price is found.
- Calculate profit by subtracting minPrice from the current price.
- Update maxProfit whenever a higher profit is found.
- Return maxProfit.

Time Complexity: O(n)
Space Complexity: O(1)
*/


class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }
}
