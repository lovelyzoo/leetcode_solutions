package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestSpiralMatrix {
    @DisplayName("Minimal array")
    @Test
    public void testMinimal()
    {

        SpiralMatrix spiralMatrix = new SpiralMatrix();
        int[][] matrix =  {{1}};
        List<Integer> expectedValue = List.of(1);

        assertEquals(expectedValue, spiralMatrix.spiralOrder(matrix));
    }

    @DisplayName("Example 1")
    @Test
    public void testExample1()
    {

        SpiralMatrix spiralMatrix = new SpiralMatrix();
        int[][] matrix =  {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        List<Integer> expectedValue = List.of(1,2,3,6,9,8,7,4,5);

        assertEquals(expectedValue, spiralMatrix.spiralOrder(matrix));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2()
    {

        SpiralMatrix spiralMatrix = new SpiralMatrix();
        int[][] matrix =  {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        List<Integer> expectedValue = List.of(1,2,3,4,8,12,11,10,9,5,6,7);

        assertEquals(expectedValue, spiralMatrix.spiralOrder(matrix));
    }
}
