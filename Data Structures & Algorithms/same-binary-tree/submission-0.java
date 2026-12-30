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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // NOTE: for tree problems, or others that need nulls,
        //   use LinkedList instead of ArrayDeque for Stacks.
        final var stack1 = new LinkedList<TreeNode>();
        final var stack2 = new LinkedList<TreeNode>();
        stack1.push(p);
        stack2.push(q);

        while (!stack1.isEmpty() && !stack2.isEmpty()) {
            for (int i = stack1.size(); i > 0; i--) {
                var pNode = stack1.poll();
                var qNode = stack2.poll();

                if (pNode == null && qNode == null)
                    continue;

                if (pNode == null || qNode == null || pNode.val != qNode.val)
                    return false;

                stack1.push(pNode.left);
                stack1.push(pNode.right);
                stack2.push(qNode.left);
                stack2.push(qNode.right);
            }
        }

        return true;
    }
}
