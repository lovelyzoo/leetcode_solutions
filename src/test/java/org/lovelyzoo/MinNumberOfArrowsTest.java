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

}