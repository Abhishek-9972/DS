package DS.BinaryTree.a33BinaryTreeUpsideDown;

import DS.BinaryTree.a01Traversal.TreeNode;

public class BinaryTreeUpsideDown {
    public TreeNode upsideDownBinaryTree(TreeNode root) {
        if (root == null || root.left == null) {
            return root;                       // bottom of the left chain: the new root
        }

        TreeNode newRoot = upsideDownBinaryTree(root.left);   // flip everything below first

        root.left.left = root.right;           // old sibling → left child
        root.left.right = root;                // old parent  → right child
        root.left = null;                      // clear old links, or you get a loop
        root.right = null;

        return newRoot;                        // the new root is passed all the way up
    }
}
