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

                Integer previousValueSequenceLength = sequenceLengths.getOrDefault(num -1, 0);
                Integer nextValueSequenceLength = sequenceLengths.getOrDefault(num + 1, 0);

                int sequenceBegin = num - previousValueSequenceLength;
                int sequenceEnd = num + nextValueSequenceLength;
                int sequenceLength = 1 + previousValueSequenceLength + nextValueSequenceLength;

                sequenceLengths.put(sequenceBegin, sequenceLength);

                if (sequenceBegin != sequenceEnd) {
                    sequenceLengths.put(sequenceEnd, sequenceLength);
                }

                if (sequenceLength > result) {
                    result = sequenceLength;
                }
            }
        }

        return result;
    }
}
