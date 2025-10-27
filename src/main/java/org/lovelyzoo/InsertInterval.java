package org.lovelyzoo;

import java.util.ArrayList;
import java.util.List;

public class InsertInterval {

    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> solution = new ArrayList<>();

        for(int[] interval : intervals) {
            if (newInterval[0] <= interval[0] && newInterval[1] >= interval[1]) {
                // interval is contained in newInterval
                continue;
            }

            if (newInterval[1] < interval[0]) {
                // newInterval does not intersect interval
                solution.add(newInterval);
                newInterval = interval;
                continue;
            }

            if (newInterval[1] <= interval[1] || newInterval[0] <= interval[1]) {
                // newInterval partially covers interval
                newInterval[0] = Math.min(newInterval[0], interval[0]);
                newInterval[1] = Math.max(newInterval[1], interval[1]);
                continue;
            }

            solution.add(interval);
        }

        solution.add(newInterval);

        return solution.toArray(new int[0][]);

    }
}
