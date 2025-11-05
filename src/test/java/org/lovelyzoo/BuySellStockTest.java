package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BuySellStockTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[] prices = {7,1,5,3,6,4};
        BuySellStock buySellStock = new BuySellStock();
        assertEquals(5, buySellStock.maxProfit(prices));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[] prices = {7,6,4,3,1};
        BuySellStock buySellStock = new BuySellStock();
        assertEquals(0, buySellStock.maxProfit(prices));
    }

    @DisplayName("Prior minimum")
    @Test
    public void testPriorMinimum() {
        int[] prices = {7,2,4,9,1,7,10};
        BuySellStock buySellStock = new BuySellStock();
        assertEquals(9, buySellStock.maxProfit(prices));
    }

    @DisplayName("Subsequent minimum")
    @Test
    public void testSubsequentMinimum() {
        int[] prices = {7,1,4,6,2,7,9};
        BuySellStock buySellStock = new BuySellStock();
        assertEquals(8, buySellStock.maxProfit(prices));
    }

    @DisplayName("Single day's prices")
    @Test
    public void testSingleDay() {
        int[] prices = {7};
        BuySellStock buySellStock = new BuySellStock();
        assertEquals(0, buySellStock.maxProfit(prices));
    }

    @DisplayName("Descending prices")
    @Test
    public void testDescendingPrices() {
        int[] prices = {4,3,2,1};
        BuySellStock buySellStock = new BuySellStock();
        assertEquals(0, buySellStock.maxProfit(prices));
    }

    @DisplayName("Ascending prices")
    @Test
    public void testAscendingPrices() {
        int[] prices = {1,2,3,4};
        BuySellStock buySellStock = new BuySellStock();
        assertEquals(3, buySellStock.maxProfit(prices));
    }
}