package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinNumberOfArrowsTest {

    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[][] points = {{10,16},{2,8},{1,6},{7,12}};
        MinNumberOfArrows minNumberOfArrows = new MinNumberOfArrows();
        assertEquals(2, minNumberOfArrows.findMinArrowShots(points));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[][] points =
                {{1,2},{3,4},{5,6},{7,8}};
        MinNumberOfArrows minNumberOfArrows = new MinNumberOfArrows();
        assertEquals(4, minNumberOfArrows.findMinArrowShots(points));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        int[][] points = {{1,2},{2,3},{3,4},{4,5}};
        MinNumberOfArrows minNumberOfArrows = new MinNumberOfArrows();
        assertEquals(2, minNumberOfArrows.findMinArrowShots(points));
    }

}