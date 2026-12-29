/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public TreeNode invertTree(TreeNode root) {
        final var head = root;
        traverse(root);
        return head;
    }

    private void traverse(TreeNode root) {
        if (root == null)
            return;

        var temp = root.right;
        root.right = root.left;
        root.left = temp;

        traverse(root.left);
        traverse(root.right);
    }
}
