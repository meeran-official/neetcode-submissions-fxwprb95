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
    int val;
    public TreeNode insertIntoBST(TreeNode root, int val) {
        this.val = val;
        return bst(root);
    }
    private TreeNode bst(TreeNode root) {
        if(root == null) return new TreeNode(val);
        if(val < root.val) {
            root.left = bst(root.left);
        } else {
            root.right = bst(root.right);
        }
        return root;
    }
}