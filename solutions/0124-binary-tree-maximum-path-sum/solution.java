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
    int best = Integer.MIN_VALUE;
    int helper(TreeNode node) {
        if (node==null) {
            return 0;
        }
        int left = Math.max(helper(node.left),0);
        int right = Math.max(helper(node.right),0);
        best = Math.max(node.val + left + right,best);
        return node.val + Math.max(left,right);
    }
    public int maxPathSum(TreeNode root) {
        helper(root);
        return best;
    }
}
