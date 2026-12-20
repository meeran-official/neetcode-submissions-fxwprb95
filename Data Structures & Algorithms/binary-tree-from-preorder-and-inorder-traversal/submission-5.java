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
    int p;
    Map<Integer, Integer> map;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.p = 0;
        map = new HashMap<>();
        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return dfs(preorder, inorder, 0, inorder.length - 1);
    }
    private TreeNode dfs(int[] pre, int[] in, int l, int r) {
        if(l > r) return null;
        int val = pre[p++];
        TreeNode node = new TreeNode(val);
        int m = map.get(val);
        node.left = dfs(pre, in, l, m - 1);
        node.right = dfs(pre, in, m + 1, r);
        return node;
    }
}
