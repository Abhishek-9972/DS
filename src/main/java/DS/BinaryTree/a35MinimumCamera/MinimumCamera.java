package DS.BinaryTree.a35MinimumCamera;

import DS.BinaryTree.a01Traversal.TreeNode;

public class MinimumCamera {
    private static final int NOT_COVERED = 0;
    private static final int HAS_CAMERA = 1;
    private static final int COVERED = 2;

    private int cameras;

    public int minCameraCover(TreeNode root) {
        cameras = 0;
        if (dfs(root) == NOT_COVERED) {
            cameras++;                       // the root has no parent to cover it
        }
        return cameras;
    }

    private int dfs(TreeNode node) {
        if (node == null) return COVERED;    // nothing to watch; don't force a camera on leaves

        int left = dfs(node.left);           // children first (post-order)
        int right = dfs(node.right);

        if (left == NOT_COVERED || right == NOT_COVERED) {
            cameras++;                       // a child needs me
            return HAS_CAMERA;
        }
        if (left == HAS_CAMERA || right == HAS_CAMERA) {
            return COVERED;                  // a child's camera watches me
        }
        return NOT_COVERED;                  // let my parent handle me
    }
}
