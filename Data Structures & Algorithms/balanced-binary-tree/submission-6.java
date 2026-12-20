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
    boolean isBalanced;
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;
        isBalanced = true;
        dfs(root);
        return isBalanced;
    }
    private int dfs(TreeNode root) {
        if(root == null || !isBalanced) return 0;
        int l = dfs(root.left);
        int r = dfs(root.right);
        if(!isBalanced) return 0;
        isBalanced = Math.abs(l - r) <= 1;
        return 1 + (l >= r ? l : r);
    }
}
