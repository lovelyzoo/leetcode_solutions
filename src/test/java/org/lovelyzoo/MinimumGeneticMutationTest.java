package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinimumGeneticMutationTest {

    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        String startGene = "AACCGGTT";
        String endGene = "AACCGGTA";
        String[] bank = {"AACCGGTA"};

        MinimumGeneticMutation minimumGeneticMutation = new MinimumGeneticMutation();

        assertEquals(1 , minimumGeneticMutation.minMutation(startGene, endGene, bank));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        String startGene = "AACCGGTT";
        String endGene = "AAACGGTA";
        String[] bank = {"AACCGGTA","AACCGCTA","AAACGGTA"};

        MinimumGeneticMutation minimumGeneticMutation = new MinimumGeneticMutation();

        assertEquals(2 , minimumGeneticMutation.minMutation(startGene, endGene, bank));
    }

    @DisplayName("Zero differences in alleles is not a mutation")
    @Test
    public void testZeroDifferences() {
        String gene1 = "AACCGGTT";
        String gene2 = "AACCGGTT";

        MinimumGeneticMutation minimumGeneticMutation = new MinimumGeneticMutation();

        assertFalse(minimumGeneticMutation.isMutation(gene1, gene2));
    }

    @DisplayName("Single difference in alleles is a mutation")
    @Test
    public void testSingleDifferences() {
        String gene1 = "AACCGGTA";
        String gene2 = "AACCGGTT";

        MinimumGeneticMutation minimumGeneticMutation = new MinimumGeneticMutation();

        assertTrue(minimumGeneticMutation.isMutation(gene1, gene2));
    }

    @DisplayName("Two differences in alleles is not a mutation")
    @Test
    public void testTwoDifferences() {
        String gene1 = "AACCGGTT";
        String gene2 = "AAAAGGTT";

        MinimumGeneticMutation minimumGeneticMutation = new MinimumGeneticMutation();

        assertFalse(minimumGeneticMutation.isMutation(gene1, gene2));
    }
}