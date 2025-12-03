package org.lovelyzoo;

import java.util.*;

// 133. Clone Graph
public class CloneGraph {
    // Definition for a Node.
    private class Node {
        public int val;
        public List<Node> neighbors;
        public Node() {
            val = 0;
            neighbors = new ArrayList<Node>();
        }
        public Node(int _val) {
            val = _val;
            neighbors = new ArrayList<Node>();
        }
        public Node(int _val, ArrayList<Node> _neighbors) {
            val = _val;
            neighbors = _neighbors;
        }
    }

    Map<Node, Node> added;
    Deque<Node> queue;

    private Node map(Node node) {
        Node mappedNode = new Node(node.val);
        added.put(node, mappedNode);
        queue.push(node);
        return mappedNode;
    }

    private Node getMapped(Node node) {
        if (added.containsKey(node)) {
            return added.get(node);
        } else {
            return map(node);
        }
    }

    private void addNeighbors(Node node) {
        Node mappedNode = getMapped(node);

        for (Node neighbor : node.neighbors) {
            Node mappedNeighbor = getMapped(neighbor);
            mappedNode.neighbors.add(mappedNeighbor);
        }

    }

    public Node cloneGraph(Node node) {
        queue = new ArrayDeque<>();
        added = new HashMap<>();

        if (node == null) {
            return node;
        }

        Node returnValue = map(node);
        while (queue.size() > 0) {
            addNeighbors(queue.pop());
        }

        return returnValue;
    }
}
