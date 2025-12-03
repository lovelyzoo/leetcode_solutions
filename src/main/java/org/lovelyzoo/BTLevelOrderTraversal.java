package org.lovelyzoo;

import java.util.ArrayList;
import java.util.List;

// 102. Binary Tree Level Order Traversal
public class BTLevelOrderTraversal {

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

    private class LevelSummary {
        List<Integer> currentLevelIntegers;
        List<TreeNode> nextLevelNodes;

        LevelSummary() {
            currentLevelIntegers = new ArrayList<>();
            nextLevelNodes = new ArrayList<>();
        }
    }

    private LevelSummary parseLevel(List<TreeNode> currentLevelNodes) {
        LevelSummary levelSummary = new LevelSummary();

        for(TreeNode currentLevelNode : currentLevelNodes) {
            levelSummary.currentLevelIntegers.add(currentLevelNode.val);
            if (currentLevelNode.left != null) {
                levelSummary.nextLevelNodes.add(currentLevelNode.left);
            }
            if (currentLevelNode.right != null) {
                levelSummary.nextLevelNodes.add(currentLevelNode.right);
            }
        }

        return levelSummary;
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<TreeNode> currentLevelNodes = new ArrayList<>();
        List<List<Integer>> levelOrderTraversal = new ArrayList<>();

        if (root != null) {
            currentLevelNodes.add(root);
        }

        while (currentLevelNodes.size() > 0) {
            LevelSummary levelSummary = parseLevel(currentLevelNodes);
            if(levelSummary.currentLevelIntegers.size() > 0) {
                levelOrderTraversal.add(levelSummary.currentLevelIntegers);
            }
            currentLevelNodes = levelSummary.nextLevelNodes;
        }
        return levelOrderTraversal;
    }
}
