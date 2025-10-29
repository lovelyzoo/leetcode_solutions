package org.lovelyzoo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 138. Copy List with Random Pointer
 */
public class CopyRandomList {
    public static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    private List<Node> newNodes;
    private Map<Integer, Node> newNodeIndexToRandomNodeMap;
    private Map<Node, Node> oldNodeToNewNodeMap;

    // When submitting, move the initialisation to the beginning of copyRandomList
    CopyRandomList() {
        newNodes = new ArrayList<>();
        newNodeIndexToRandomNodeMap = new HashMap<>();
        oldNodeToNewNodeMap = new HashMap<>();
    }

    private Node createNewNode(Node sourceNode) {
        Node newNode = new Node(sourceNode.val);
        newNodes.add(newNode);
        if (sourceNode.random != null) {
            newNodeIndexToRandomNodeMap.put(newNodes.size() - 1, sourceNode.random);
        }
        oldNodeToNewNodeMap.put(sourceNode, newNode);
        return newNode;
    }

    public Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        Node currentNode = head;
        Node previous = null;

        while (currentNode != null) {

            Node newNode = createNewNode(currentNode);
            if (previous != null) {
                previous.next = newNode;
            }
            previous = newNode;

            currentNode = currentNode.next;
        }

        for (Integer index : newNodeIndexToRandomNodeMap.keySet()) {
            newNodes.get(index).random = oldNodeToNewNodeMap.get(newNodeIndexToRandomNodeMap.get(index));
        }

        return newNodes.getFirst();
    }
}
