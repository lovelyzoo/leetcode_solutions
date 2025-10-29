package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CopyRandomListTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1 () {
        // Given
        CopyRandomList.Node node0 = new CopyRandomList.Node(7);
        CopyRandomList.Node node1 = new CopyRandomList.Node(13);
        CopyRandomList.Node node2 = new CopyRandomList.Node(11);
        CopyRandomList.Node node3 = new CopyRandomList.Node(10);
        CopyRandomList.Node node4 = new CopyRandomList.Node(1);

        node0.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;

        node1.random = node0;
        node2.random = node4;
        node3.random = node2;
        node4.random = node0;

        // When
        CopyRandomList copyRandomList = new CopyRandomList();
        CopyRandomList.Node currentNode = copyRandomList.copyRandomList(node0);

        // Then
        assertNotEquals(node0, currentNode);
        assertEquals(7, currentNode.val);
        assertNull(currentNode.random);
        assertNotEquals(node1, currentNode.next);

        currentNode = currentNode.next;
        assertEquals(13, currentNode.val);
        assertNotEquals(node1, currentNode.random);
        assertEquals(7, currentNode.random.val);
        assertNotEquals(node2, currentNode.next);

        currentNode = currentNode.next;
        assertEquals(11, currentNode.val);
        assertNotEquals(node4, currentNode.random);
        assertEquals(1, currentNode.random.val);
        assertNotEquals(node3, currentNode.next);

        currentNode = currentNode.next;
        assertEquals(10, currentNode.val);
        assertNotEquals(node2, currentNode.random);
        assertEquals(11, currentNode.random.val);
        assertNotEquals(node4, currentNode.next);

        currentNode = currentNode.next;
        assertEquals(1, currentNode.val);
        assertNotEquals(node1, currentNode.random);
        assertEquals(7, currentNode.random.val);
        assertNull(currentNode.next);
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2 () {
        // Given
        CopyRandomList.Node node0 = new CopyRandomList.Node(1);
        CopyRandomList.Node node1 = new CopyRandomList.Node(2);

        node0.next = node1;

        node0.random = node1;
        node1.random = node1;

        // When
        CopyRandomList copyRandomList = new CopyRandomList();
        CopyRandomList.Node currentNode = copyRandomList.copyRandomList(node0);

        // Then
        assertNotEquals(node0, currentNode);
        assertEquals(1, currentNode.val);
        assertNotEquals(node1, currentNode.random);
        assertEquals(2, currentNode.random.val);
        assertNotEquals(node1, currentNode.next);

        currentNode = currentNode.next;
        assertEquals(2, currentNode.val);
        assertNotEquals(node1, currentNode.random);
        assertEquals(2, currentNode.random.val);
        assertNull(currentNode.next);
    }

    @DisplayName("Example 3")
    @Test
    public void testExample3 () {
        // Given
        CopyRandomList.Node node0 = new CopyRandomList.Node(3);
        CopyRandomList.Node node1 = new CopyRandomList.Node(3);
        CopyRandomList.Node node2 = new CopyRandomList.Node(3);

        node0.next = node1;
        node1.next = node2;

        node1.random = node0;

        // When
        CopyRandomList copyRandomList = new CopyRandomList();
        CopyRandomList.Node currentNode = copyRandomList.copyRandomList(node0);

        // Then
        assertNotEquals(node0, currentNode);
        assertEquals(3, currentNode.val);
        assertNull(currentNode.random);
        assertNotEquals(node1, currentNode.next);

        currentNode = currentNode.next;
        assertEquals(3, currentNode.val);
        assertNotEquals(node0, currentNode.random);
        assertEquals(3, currentNode.random.val);
        assertNotEquals(node2, currentNode.next);

        currentNode = currentNode.next;
        assertEquals(3, currentNode.val);
        assertNull(currentNode.random);
        assertNull(currentNode.next);
    }
}