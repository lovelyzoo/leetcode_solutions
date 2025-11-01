package org.lovelyzoo;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/**
 * 77. Combinations
 */
public class Combinations {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();

        // build the initial combination
        List<Integer> currentCombination = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            currentCombination.add(i + 1);
        }

        boolean foundNewCombination = true;
        while (foundNewCombination) {

            result.add(new ArrayList<>(currentCombination));

            int currentMax = n;
            for (int i = currentCombination.size() - 1; i >= 0; i--) {
                int currentValue = currentCombination.get(i);

                if (currentValue < currentMax) {
                    // Increment the current value
                    currentCombination.set(i, currentValue + 1);
                    break;
                } else if (i == 0) {
                    foundNewCombination = false;
                } else if (currentCombination.get(i - 1) < currentMax - 1) {
                    // 'Reset' the current combination
                    int newValue = currentCombination.get(i - 1) + 1;
                    for (int j = i - 1; j < currentCombination.size(); j++) {
                        currentCombination.set(j, newValue++);

                    }
                    break;
                }
                currentMax--;
            }
        }
        return result;
    }
}
