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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return root;
        if(key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if(key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if(root.left == null) return root.right;
            if(root.right == null) return root.left;
            // TreeNode cur = root.right;
            root.right = deleteSuccessor(root, root.right, key);
            // while(cur.left != null) {
            //     cur = cur.left;
            // }
            // swap(root, cur);
            // root.right = deleteNode(root.right, key);
            return root;
        }
        return root;
    }
    private TreeNode deleteSuccessor(TreeNode root, TreeNode cur, int key) {
        if(cur.left == null) {
            swap(root, cur);
            return cur.right;
        }
        cur.left = deleteSuccessor(root, cur.left, key);
        return cur;
    }
    private void swap(TreeNode root, TreeNode cur) {
        int tmp = root.val;
        root.val = cur.val;
        cur.val = tmp;
    }
}