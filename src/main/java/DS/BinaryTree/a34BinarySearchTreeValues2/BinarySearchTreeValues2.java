package DS.BinaryTree.a34BinarySearchTreeValues2;

import DS.BinaryTree.a01Traversal.TreeNode;

import java.util.*;

public class BinarySearchTreeValues2 {

    public List<Integer> closestKValues(
            TreeNode root, double target, int k) {

        Stack<TreeNode> predecessors = new Stack<>();
        Stack<TreeNode> successors = new Stack<>();

        initializePredecessors(root, target, predecessors);
        initializeSuccessors(root, target, successors);

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < k; i++) {

            if (predecessors.isEmpty()) {
                result.add(getNextSuccessor(successors));
            }
            else if (successors.isEmpty()) {
                result.add(getNextPredecessor(predecessors));
            }
            else if (Math.abs(predecessors.peek().val - target)
                    < Math.abs(successors.peek().val - target)) {

                result.add(getNextPredecessor(predecessors));

            } else {
                result.add(getNextSuccessor(successors));
            }
        }

        return result;
    }

    private void initializePredecessors(
            TreeNode root, double target, Stack<TreeNode> stack) {

        while (root != null) {

            if (root.val <= target) {
                stack.push(root);
                root = root.right;
            } else {
                root = root.left;
            }
        }
    }

    private void initializeSuccessors(
            TreeNode root, double target, Stack<TreeNode> stack) {

        while (root != null) {

            if (root.val > target) {
                stack.push(root);
                root = root.left;
            } else {
                root = root.right;
            }
        }
    }

    private int getNextPredecessor(Stack<TreeNode> stack) {

        TreeNode node = stack.pop();
        int value = node.val;

        node = node.left;

        while (node != null) {
            stack.push(node);
            node = node.right;
        }

        return value;
    }

    private int getNextSuccessor(Stack<TreeNode> stack) {

        TreeNode node = stack.pop();
        int value = node.val;

        node = node.right;

        while (node != null) {
            stack.push(node);
            node = node.left;
        }

        return value;
    }
}