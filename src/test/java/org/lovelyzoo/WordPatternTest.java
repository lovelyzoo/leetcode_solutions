package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WordPatternTest {

    @DisplayName("Pattern is shorter than word count")
    @Test
    public void testPatternShorter() {
        WordPattern wordPattern = new WordPattern();
        assertFalse(wordPattern.wordPattern("abb", "dog cat cat dog"));
    }

    @DisplayName("Pattern is longer than word count")
    @Test
    public void testPatternLonger() {
        WordPattern wordPattern = new WordPattern();
        assertFalse(wordPattern.wordPattern("abbaa", "dog cat cat dog"));
    }

    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        WordPattern wordPattern = new WordPattern();
        assertTrue(wordPattern.wordPattern("abba", "dog cat cat dog"));
    }
        
    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        WordPattern wordPattern = new WordPattern();
        assertFalse(wordPattern.wordPattern("abba", "dog cat cat fish"));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        WordPattern wordPattern = new WordPattern();
        assertFalse(wordPattern.wordPattern("aaaa", "dog cat cat dog"));
    }
}