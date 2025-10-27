package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class InsertIntervalTest {

    @DisplayName("Add new interval at beginning")
    @Test
    public void testAddNewIntervalAtBeginning() {
        InsertInterval insertInterval = new InsertInterval();
        int[][] intervals = {{4, 5}, {6, 9}};
        int[] newInterval = {1, 3};
        int[][] expected = {{1, 3}, {4, 5}, {6, 9}};

        assertTrue(Arrays.deepEquals(expected, insertInterval.insert(intervals, newInterval)));
    }

    @DisplayName("Add new interval at end")
    @Test
    public void testAddNewIntervalAtEnd() {
        InsertInterval insertInterval = new InsertInterval();
        int[][] intervals = {{1, 3}, {4, 5}};
        int[] newInterval = {6, 9};
        int[][] expected = {{1, 3}, {4, 5}, {6, 9}};

        assertTrue(Arrays.deepEquals(expected, insertInterval.insert(intervals, newInterval)));
    }

    @DisplayName("Add new interval")
    @Test
    public void testAddNewInterval() {
        InsertInterval insertInterval = new InsertInterval();
        int[][] intervals = {{1, 3}, {6, 9}};
        int[] newInterval = {4, 5};
        int[][] expected = {{1, 3}, {4, 5}, {6, 9}};

        assertTrue(Arrays.deepEquals(expected, insertInterval.insert(intervals, newInterval)));
    }

    @DisplayName("New interval is absorbed by existing interval")
    @Test
    public void testNewIntervalAbsorbed() {
        InsertInterval insertInterval = new InsertInterval();
        int[][] intervals = {{1, 3}, {6, 9}};
        int[] newInterval = {7, 8};
        int[][] expected = {{1, 3}, {6, 9}};

        assertTrue(Arrays.deepEquals(expected, insertInterval.insert(intervals, newInterval)));
    }

    @DisplayName("New interval absorbs existing interval")
    @Test
    public void testNewIntervalAbsorbs() {
        InsertInterval insertInterval = new InsertInterval();
        int[][] intervals = {{1, 3}, {6, 9}};
        int[] newInterval = {5, 11};
        int[][] expected = {{1, 3}, {5, 11}};

        assertTrue(Arrays.deepEquals(expected, insertInterval.insert(intervals, newInterval)));
    }

    @DisplayName("New interval absorbs existing interval and touches subseqent interval")
    @Test
    public void testNewIntervalAbsorbsAndTouches() {
        InsertInterval insertInterval = new InsertInterval();
        int[][] intervals = {{1, 3}, {6, 9}, {11, 14}, {17, 19}};
        int[] newInterval = {5, 11};
        int[][] expected = {{1, 3}, {5, 14}, {17, 19}};

        assertTrue(Arrays.deepEquals(expected, insertInterval.insert(intervals, newInterval)));
    }

    @DisplayName("Example 1")
    @Test
    public void testExample1()
    {
        InsertInterval insertInterval = new InsertInterval();
        int[][] intervals = {{1, 3}, {6, 9}};
        int[] newInterval = {2, 5};
        int[][] expected = {{1, 5}, {6, 9}};

        assertTrue(Arrays.deepEquals(expected, insertInterval.insert(intervals, newInterval)));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2()
    {
        InsertInterval insertInterval = new InsertInterval();
        int[][] intervals = {{1,2},{3,5},{6,7},{8,10},{12,16}};
        int[] newInterval = {4,8};
        int[][] expected = {{1,2},{3,10},{12,16}};

        assertTrue(Arrays.deepEquals(expected, insertInterval.insert(intervals, newInterval)));
    }
}
