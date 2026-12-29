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
    private int maxedges=0;
    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return maxedges;
    }
    private int dfs(TreeNode node){
        if(node == null){
            return 0;
        }
        int leftsubtree = dfs(node.left);
        int rightsubtree = dfs(node.right);
        int leftpath=0;
        int rightpath=0;
        if(node.left!=null && node.left.val==node.val){
            leftpath=leftsubtree+1;
        }
        if(node.right!=null && node.right.val==node.val){
            rightpath=rightsubtree+1;
        }
        maxedges=Math.max(maxedges,leftpath+rightpath);
        return Math.max(leftpath,rightpath);
    }
}