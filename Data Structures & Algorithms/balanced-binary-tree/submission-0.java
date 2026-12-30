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
    public boolean isBalanced(TreeNode root) {
        final var stack = new ArrayDeque<TreeNode>();
        final var depths = new HashMap<TreeNode, Integer>();
        TreeNode node = root;
        TreeNode last = null;

        while (!stack.isEmpty() || node != null) {
            if (node != null) {
                stack.push(node);
                node = node.left;
            } else {
                node = stack.peek();

                if (node.right == null || last == node.right) {
                    int left = depths.getOrDefault(node.left, 0);
                    int right = depths.getOrDefault(node.right, 0);

                    if (Math.abs(left - right) > 1)
                        return false;

                    depths.put(node, 1 + Math.max(left, right));

                    last = stack.poll();
                    node = null;
                } else {
                    node = node.right;
                }
            }
        }

        return true;
    }
}
