package org.lovelyzoo;


import java.util.HashSet;
import java.util.Set;

// 226. Invert Binary Tree
public class InvertBinaryTree {
    private class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    Set<TreeNode> visted = new HashSet<>();

    public void reverseNode (TreeNode node) {
        TreeNode temp = node.left;
        node.left = node.right;
        node.right = temp;
    }

    public void traverse(TreeNode node) {
        boolean needsReversal = false;
        if (node.left != null) {
            traverse(node.left);
            needsReversal = true;
        }
        if (node.right != null) {
            traverse(node.right);
            needsReversal = true;
        }
        if (needsReversal)
            reverseNode(node);
    }

    public TreeNode invertTree(TreeNode root) {
        if (root != null) {
            traverse(root);
        }
        return root;
    }

}
