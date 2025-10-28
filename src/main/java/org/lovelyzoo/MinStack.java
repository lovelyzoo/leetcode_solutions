package org.lovelyzoo;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 155. Min Stack
 */
public class MinStack {

    class MinStackElement {
        private Integer value;
        private Integer currentMinimum;

        MinStackElement(Integer value, Integer currentMinimum) {
            this.value = value;
            this.currentMinimum = currentMinimum;
        }

        public Integer getValue() {
            return value;
        }

        public Integer getCurrentMinimum() {
            return currentMinimum;
        }
    }

    private Deque<MinStackElement> stack;

    MinStack() {
        stack = new ArrayDeque<>();
    }

    void push(int val) {
        Integer newMinimum = stack.size() == 0 ? val : Math.min(stack.peekFirst().getCurrentMinimum(), val);
        MinStackElement minStackElement = new MinStackElement(val, newMinimum);
        stack.push(minStackElement);
    }

    void pop() {
        stack.pop();
    }

    int top() {
        return stack.peekFirst().getValue();
    }

    int getMin() {
        return stack.peekFirst().getCurrentMinimum();
    }
}
