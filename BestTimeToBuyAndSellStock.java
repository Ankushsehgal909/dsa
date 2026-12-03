/**
 * LeetCode 121 - Best Time to Buy and Sell Stock
 * You are given an array prices where prices[i] is the price of a given stock on the ith day.
 * You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.
 * Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
 */
public class BestTimeToBuyAndSellStock {

    /**
     * Approach 1: One Pass - O(n) time, O(1) space
     * Track min price so far, compute max profit
     */
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else {
                int profit = price - minPrice;
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }
        return maxProfit;
    }

    /**
     * Approach 2: Kadane's Algorithm variant - O(n) time, O(1) space
     * Track max difference (profit) using running difference
     */
    public int maxProfitKadane(int[] prices) {
        int maxProfit = 0;
        int currentProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            currentProfit = Math.max(0, currentProfit + prices[i] - prices[i - 1]);
            maxProfit = Math.max(maxProfit, currentProfit);
        }
        return maxProfit;
    }

    /**
     * Approach 3: Two Pointers - O(n) time, O(1) space
     * Left pointer at buy day, right at sell day
     */
    public int maxProfitTwoPointers(int[] prices) {
        int left = 0;  // Buy day
        int maxProfit = 0;

        for (int right = 1; right < prices.length; right++) {
            if (prices[right] < prices[left]) {
                left = right;  // Found better buy day
            } else {
                maxProfit = Math.max(maxProfit, prices[right] - prices[left]);
            }
        }
        return maxProfit;
    }

    /**
     * Approach 4: Brute Force - O(n^2) time, O(1) space
     * Check all pairs (for comparison/educational purposes)
     */
    public int maxProfitBruteForce(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        return maxProfit;
    }

    /**
     * Approach 5: Divide and Conquer - O(n log n) time, O(log n) space
     * Recursively find max profit in left half, right half, and cross
     */
    public int maxProfitDivideConquer(int[] prices) {
        if (prices.length < 2) return 0;
        return maxProfitHelper(prices, 0, prices.length - 1);
    }

    private int maxProfitHelper(int[] prices, int left, int right) {
        if (left >= right) return 0;
        if (left + 1 == right) {
            return Math.max(0, prices[right] - prices[left]);
        }

        int mid = left + (right - left) / 2;
        int leftProfit = maxProfitHelper(prices, left, mid);
        int rightProfit = maxProfitHelper(prices, mid + 1, right);

        // Cross profit: min in left, max in right
        int minLeft = Integer.MAX_VALUE;
        for (int i = left; i <= mid; i++) {
            minLeft = Math.min(minLeft, prices[i]);
        }
        int maxRight = Integer.MIN_VALUE;
        for (int i = mid + 1; i <= right; i++) {
            maxRight = Math.max(maxRight, prices[i]);
        }
        int crossProfit = Math.max(0, maxRight - minLeft);

        return Math.max(Math.max(leftProfit, rightProfit), crossProfit);
    }

    public static void main(String[] args) {
        BestTimeToBuyAndSellStock solution = new BestTimeToBuyAndSellStock();

        int[] prices1 = {7, 1, 5, 3, 6, 4};
        System.out.println("Max profit: " + solution.maxProfit(prices1));  // 5

        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println("Max profit: " + solution.maxProfit(prices2));  // 0

        int[] prices3 = {2, 4, 1};
        System.out.println("Max profit: " + solution.maxProfit(prices3));  // 2
    }
}