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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null || subRoot == null)
            return true;

        final var stack1 = new LinkedList<TreeNode>();
        stack1.push(root);

        var result = false;

        while (!stack1.isEmpty()) {
            var node = stack1.poll();

            if (node == null)
                continue;

            if (node.val == subRoot.val) {
                if (isSubTree(node, subRoot)) {
                    return true;
                }
            }

            stack1.push(node.right);
            stack1.push(node.left);
        }

        return result;
    }

    private boolean isSubTree(TreeNode root, TreeNode subRoot) {
        final var stack1 = new LinkedList<TreeNode>();
        final var stack2 = new LinkedList<TreeNode>();
        stack1.push(root);
        stack2.push(subRoot);

        while (!stack1.isEmpty() || !stack2.isEmpty()) {
            var node = stack1.poll();
            var subNode = stack2.poll();

            if (node == null && subNode == null)
                continue;

            if (node == null || subNode == null || node.val != subNode.val)
                return false;

            stack1.push(node.right);
            stack1.push(node.left);
            stack2.push(subNode.right);
            stack2.push(subNode.left);
        }

        return true;
    }
}
