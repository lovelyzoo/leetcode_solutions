package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseWordsTest {

    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        String s = "the sky is blue";
        String expected = "blue is sky the";

        ReverseWords reverseWords = new ReverseWords();

        assertEquals(expected, reverseWords.reverseWords(s));
    }


    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        String s = "  hello world  ";
        String expected = "world hello";

        ReverseWords reverseWords = new ReverseWords();

        assertEquals(expected, reverseWords.reverseWords(s));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        String s = "a good   example";
        String expected = "example good a";

        ReverseWords reverseWords = new ReverseWords();

        assertEquals(expected, reverseWords.reverseWords(s));
    }
}