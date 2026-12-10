package DS.BinaryTree.a31HouseRobber03;

import DS.BinaryTree.a01Traversal.TreeNode;

/**
 * https://leetcode.com/problems/house-robber-iii/description/
 */
public class HouseRobber3 {


    public int rob(TreeNode root) {
        int[] result = helper(root);

        return Math.max(result[0], result[1]);
    }

    int[] helper(TreeNode root) {

        if (root == null) {
            return new int[]{0, 0};
        }

        int[] left = helper(root.left);
        int[] right = helper(root.right);

        // Option 1: Skip current house
        int skip = Math.max(left[0], left[1])
                + Math.max(right[0], right[1]);

        // Option 2: Rob current house
        int rob = root.val + left[0] + right[0];

        return new int[]{skip, rob};
    }
}

