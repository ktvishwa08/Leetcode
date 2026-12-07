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
    public int minDepth(TreeNode root) {
        if(root==null) return 0;
        int maxLeft = minDepth(root.left);
        int maxRight = minDepth(root.right);
        if(root.left==null||root.right==null)
        return Math.max(maxLeft, maxRight)+1;
        return Math.min(maxLeft, maxRight)+1;
    }
}