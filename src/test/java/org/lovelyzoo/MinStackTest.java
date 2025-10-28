package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinStackTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        MinStack minStack = new MinStack();

        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        assertEquals(-3, minStack.getMin());
        minStack.pop();
        assertEquals(0, minStack.top());
        assertEquals(-2, minStack.getMin());
    }

    @DisplayName("Check initial minimum")
    @Test
    public void testInitialMinimum() {
        MinStack minStack = new MinStack();

        minStack.push(5);
        assertEquals(5, minStack.getMin());
    }

}