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
    List<Integer> res;
    public List<Integer> rightSideView(TreeNode root) {
        res = new ArrayList<>();
        dfs(root, 0);   
        return res;
    }
    private void dfs(TreeNode root, int lvl) {
        if(root == null) return;
        if(res.size() == lvl) res.add(root.val);
        res.set(lvl, root.val);
        dfs(root.left, lvl + 1);
        dfs(root.right, lvl + 1);
    }
}
