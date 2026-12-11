package DS.BinaryTree.a32SecondMinBinaryTree;

import DS.BinaryTree.a01Traversal.TreeNode;

public class SecondMinNode {

    int secondMin = Integer.MAX_VALUE;

    public int findSecondMinimumValue(TreeNode root) {

        int min = root.val;

        dfs(root, min);

        return secondMin == Integer.MAX_VALUE ? -1 : secondMin;
    }

    void dfs(TreeNode root, int min) {

        if (root == null) {
            return;
        }

        // Found a value greater than minimum
        if (root.val > min) {
            secondMin = Math.min(secondMin, root.val);
            return;
        }

        dfs(root.left, min);
        dfs(root.right, min);
    }
}

