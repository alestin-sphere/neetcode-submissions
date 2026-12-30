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
    private record Entry(TreeNode node, int maxVal) {};

    public int goodNodes(TreeNode root) {
        final var stack = new LinkedList<Entry>();
        stack.push(new Entry(root, Integer.MIN_VALUE));

        var goodNodes = 0;

        while (!stack.isEmpty()) {
            var entry = stack.pop();
            var curr = entry.node;

            if (curr == null)
                continue;
            
            goodNodes += (curr.val >= entry.maxVal) ? 1 : 0;
            var maxVal = Math.max(curr.val, entry.maxVal);

            stack.push(new Entry(curr.right, maxVal));
            stack.push(new Entry(curr.left, maxVal));
        }

        return goodNodes;
    }
}
