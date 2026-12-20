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

class SolutionX {
    public List<Integer> rightSideView(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        List<Integer> res = new ArrayList<>();
        int val = -1;
        while(!q.isEmpty()) {
            for(int i = q.size(); i > 0; i--) {
                TreeNode node = q.poll();
                val = node.val;
                if(node.left != null) q.offer(node.left);
                if(node.right != null) q.offer(node.right);
            }
            res.add(val);
        }
        return res;
    }
}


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
        // res.set(lvl, root.val);
        dfs(root.right, lvl + 1);
        dfs(root.left, lvl + 1);
    }
}
