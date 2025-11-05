package org.lovelyzoo;

/**
 * 121. Best Time to Buy and Sell Stock
 */
public class BuySellStock {
    public int maxProfit(int[] prices) {
        int result = 0;
        int currentMinimum = Integer.MAX_VALUE;

        for (int price : prices) {
            currentMinimum = Math.min(price, currentMinimum);
            int currentProfit = price - currentMinimum;
            result = Math.max(currentProfit, result);
        }

        return result;
    }
}
