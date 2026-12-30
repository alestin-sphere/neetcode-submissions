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
    private record Entry(TreeNode node, int leftMax, int rightMin) {}

    public boolean isValidBST(TreeNode root) {
        final var stack = new LinkedList<Entry>();
        stack.push(new Entry(root, Integer.MIN_VALUE, Integer.MAX_VALUE));

        while (!stack.isEmpty()) {
            var entry = stack.pop();
            var curr = entry.node;

            if (curr == null)
                continue;
            
            if (!(entry.leftMax < curr.val && curr.val < entry.rightMin))
                return false;

            stack.push(new Entry(curr.right, curr.val, entry.rightMin));
            stack.push(new Entry(curr.left, entry.leftMax, curr.val));
        }

        return true;
    }
}
