package org.lovelyzoo;

public class BuySellStock2 {
    private int calculateProfit(int holding, int price) {
        return Math.max(0, price - holding);
    }

    public int maxProfit(int[] prices) {
        int result = 0;
        int holding = prices[0];

        for (int i = 1; i < prices.length - 1; i++) {
            if (prices[i] < holding) {
                holding = prices[i];
            }

            if (prices[i] > prices[i+1]) {
                result += calculateProfit(holding, prices[i]);
                holding = Integer.MAX_VALUE;
            }
        }

        result += calculateProfit(holding, prices[prices.length - 1]);

        return result;
    }
}
