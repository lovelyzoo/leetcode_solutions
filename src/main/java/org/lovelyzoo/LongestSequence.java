package org.lovelyzoo;

import java.util.HashMap;
import java.util.Map;

public class LongestSequence {
    public int longestConsecutive(int[] nums) {
        int result = 0;
        Map<Integer, Integer> sequenceLengths = new HashMap<>();

        for (int num: nums) {
            Integer currentSequenceLength = sequenceLengths.get(num);

            if (currentSequenceLength == null) {
                sequenceLengths.put(num, 1);

                Integer previousValueSequenceLength = sequenceLengths.get(num - 1);
                Integer nextValueSequenceLength = sequenceLengths.get(num + 1);

                int sequenceBegin = num;
                int sequenceEnd = num;
                int sequenceLength = 1;

                if (previousValueSequenceLength != null) {
                    sequenceBegin = num - previousValueSequenceLength;
                    sequenceLength += previousValueSequenceLength;
                }

                if (nextValueSequenceLength != null) {
                    sequenceEnd = num + nextValueSequenceLength;
                    sequenceLength += nextValueSequenceLength;
                }

                sequenceLengths.put(sequenceBegin, sequenceLength);
                sequenceLengths.put(sequenceEnd, sequenceLength);

            }
        }

        for (Integer sequenceLength : sequenceLengths.values()) {
            result = Math.max(sequenceLength, result);
        }

        return result;
    }
}
