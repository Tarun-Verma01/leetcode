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
        boolean ans = fun(p,q);
        return ans;
    }

    public boolean fun(TreeNode a, TreeNode b)
    {
        if(a == null && b == null) return true;

        if(a == null || b == null) return false;

        if(a.val != b.val) return false;

        boolean r1 = fun(a.left,b.left);
        boolean r2 = fun(a.right,b.right);

       if(r1 == true && r2 == true) return true;

       return false;
    }
}