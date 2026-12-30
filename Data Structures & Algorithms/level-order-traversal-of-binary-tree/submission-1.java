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
    public List<List<Integer>> levelOrder(TreeNode root) {
        final var output = new ArrayList<List<Integer>>();
        final var queue = new LinkedList<TreeNode>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            final var level = new ArrayList<Integer>();

            // NOTE: remember that the termination condition reevaluates each loop
            //   but the initialization happens once. That is why we decrement here
            for (int i = queue.size(); i > 0; i--) {
                var curr = queue.poll();

                if (curr == null)
                    continue;

                level.add(curr.val);
                queue.offer(curr.left);
                queue.offer(curr.right);
            }

            if (level.size() > 0) {
                output.add(level);
            }
        }

        return output;
    }
}
