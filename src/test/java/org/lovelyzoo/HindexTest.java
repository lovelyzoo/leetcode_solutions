package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HindexTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1 () {
        Hindex hindex = new Hindex();
        assertEquals(3, hindex.hIndex(new int[]{3,0,6,1,5}));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2 () {
        Hindex hindex = new Hindex();
        assertEquals(1, hindex.hIndex(new int[]{1, 3, 1}));
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3() {
        Hindex hindex = new Hindex();
        assertEquals(1, hindex.hIndex(new int[]{100}));
    }

}