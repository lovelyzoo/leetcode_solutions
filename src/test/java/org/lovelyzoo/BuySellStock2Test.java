package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BuySellStock2Test {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[] prices = {7,1,5,3,6,4};
        BuySellStock2 buySellStock2 = new BuySellStock2();
        assertEquals(7, buySellStock2.maxProfit(prices));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[] prices = {1,2,3,4,5};
        BuySellStock2 buySellStock2 = new BuySellStock2();
        assertEquals(4, buySellStock2.maxProfit(prices));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        int[] prices = {7,6,4,3,1};
        BuySellStock2 buySellStock2 = new BuySellStock2();
        assertEquals(0, buySellStock2.maxProfit(prices));
    }

    @DisplayName("Single day's prices")
    @Test
    public void testSingleDay() {
        int[] prices = {7};
        BuySellStock2 buySellStock = new BuySellStock2();
        assertEquals(0, buySellStock.maxProfit(prices));
    }

}