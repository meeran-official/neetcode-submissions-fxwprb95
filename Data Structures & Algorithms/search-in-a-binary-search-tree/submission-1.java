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
    public TreeNode searchBST(TreeNode root, int val) {
        this.val = val;
        return bSearch(root);
    }
    private TreeNode bSearch(TreeNode root) {
        if(root == null) return null;
        if(val < root.val) return bSearch(root.left);
        else if(val > root.val) return bSearch(root.right);
        else return root;
    }
}
