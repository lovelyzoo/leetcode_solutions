package org.lovelyzoo;

import java.util.*;

// 433. Minimum Genetic Mutation
public class MinimumGeneticMutation {
    Map<String, Integer> discovered;
    Deque<String> BFS;

    public boolean isMutation(String gene1, String gene2) {
        if(gene1.length() != gene2.length()) {
            return false;
        }

        int gene2Index = 0;
        int differenceCount = 0;
        for(char allelle : gene1.toCharArray()) {
            if (allelle != gene2.charAt(gene2Index)) {
                differenceCount++;
                if (differenceCount > 1) {
                    return false;
                }
            }
            gene2Index++;
        }

        if (differenceCount == 1) {
            return true;
        }

        return false;
    }

    private void addGeneToSearch(String gene, Integer steps) {
        BFS.add(gene);
        discovered.put(gene, steps);
    }

    public int minMutation(String startGene, String endGene, String[] bank) {
        BFS = new ArrayDeque<>();
        discovered = new HashMap<>();

        int returnValue = Integer.MAX_VALUE;
        addGeneToSearch(startGene, 0);

        while(BFS.size() > 0) {
            String currentGene = BFS.poll();
            Integer steps = discovered.get(currentGene);
            if (currentGene.equals(endGene)) {
                returnValue = Math.min(steps, returnValue);
            } else {
                for (String nextGene : bank) {
                    if (isMutation(currentGene, nextGene)) {
                        if (steps < discovered.getOrDefault(nextGene, Integer.MAX_VALUE)) {
                            addGeneToSearch(nextGene, steps + 1);
                        }
                    }
                }
            }
        }

        if (returnValue < Integer.MAX_VALUE) {
            return returnValue;
        }

        return -1;
    }
}
