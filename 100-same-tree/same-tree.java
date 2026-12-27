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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return check(p,q);
    }

    public boolean check(TreeNode rootP, TreeNode rootQ){
        if(rootP==null && rootQ==null) return true;
        if(rootP==null || rootQ==null) return false;
        
        if(rootP.val!=rootQ.val) return false;

        return check(rootP.left,rootQ.left) && check(rootP.right, rootQ.right);
    }
}