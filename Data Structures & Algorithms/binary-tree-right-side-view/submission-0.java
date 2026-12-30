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
    public List<Integer> rightSideView(TreeNode root) {
        final var list = new ArrayList<Integer>();
        final var queue = new LinkedList<TreeNode>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode level = null;

            for (int i = queue.size(); i > 0; i--) {
                var curr = queue.poll();

                if (curr == null)
                    continue;

                level = curr;
                queue.offer(curr.left);
                queue.offer(curr.right);
            }

            if (level != null) {
                list.add(level.val);   
            }
        }

        return list;
    }
}
