package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IsoMorphicStringsTest {

    @DisplayName("Example 1")
    @Test
    public void testExample1()
    {
        IsomorphicStrings isomorphicStrings = new IsomorphicStrings();
        assertTrue(isomorphicStrings.isIsomorphic("egg", "add"));

    }

    @DisplayName("Example 2")
    @Test
    public void testExample2()
    {
        IsomorphicStrings isomorphicStrings = new IsomorphicStrings();
        assertFalse(isomorphicStrings.isIsomorphic("foo", "bar"));

    }

    @DisplayName("Example 3")
    @Test
    public void testExample3()
    {
        IsomorphicStrings isomorphicStrings = new IsomorphicStrings();
        assertTrue(isomorphicStrings.isIsomorphic("paper", "title"));
    }

    @DisplayName("Character mapped twice")
    @Test
    public void testCharacterTwice()
    {
        IsomorphicStrings isomorphicStrings = new IsomorphicStrings();
        assertFalse(isomorphicStrings.isIsomorphic("badc", "baba"));
    }
}

