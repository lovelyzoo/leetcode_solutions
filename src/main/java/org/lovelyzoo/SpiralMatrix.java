package org.lovelyzoo;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public List<Integer> spiralOrder(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[1].length;
        List<Integer> orderedMatrix = new ArrayList<>();

        int xdir, ydir = 1;
        int minColumn, minRow = 0;
        int maxRow = m;
        int maxColumn = n;

        for (int j = 0; j < n; j++ ) {
            for (int i = 0; i < m; i++) {

            }
        }


        return orderedMatrix;
    }
}
