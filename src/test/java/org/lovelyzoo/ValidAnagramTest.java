package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidAnagramTest {

    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        String s = "anagram", t = "nagaram";
        ValidAnagram validAnagram = new ValidAnagram();
        assertTrue(validAnagram.isAnagram(s, t));
    }
    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        String s = "car", t = "rat";
        ValidAnagram validAnagram = new ValidAnagram();
        assertFalse(validAnagram.isAnagram(s, t));
    }

}