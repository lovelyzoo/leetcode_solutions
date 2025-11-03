package org.lovelyzoo;

import java.util.TreeMap;

/**
 * 274. H-Index
 */
public class Hindex {
    int hIndex(int[] citations) {
        TreeMap<Integer, Integer> citationCount = new TreeMap<>();

        int maxCitation = 0;
        for (int citation : citations) {
            citationCount.put(citation, citationCount.getOrDefault(citation, 0) + 1);
            if (citation > maxCitation) {
                maxCitation = citation;
            }
        }

        int citationTotal = 0;
        for(int citation = maxCitation; citation > 0; citation--) {
            citationTotal += citationCount.getOrDefault(citation, 0);
            if (citationTotal >= citation) {
                return citation;
            }
        }

        // Should not get here
        return 0;
    }
}
