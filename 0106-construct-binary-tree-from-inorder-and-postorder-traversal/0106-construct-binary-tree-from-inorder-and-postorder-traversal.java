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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if(inorder.length==0 && postorder.length==0) return null;

        int n = postorder.length;

        return solve(inorder, postorder, 0, n-1, 0, n-1);
    }

    public TreeNode solve (int[] inorder, int[] postorder,int instart, int inend, int poststart, int postend)
    {
        if(instart>inend)
        {
            return null;
        }
        TreeNode root = new TreeNode(postorder[postend]);

        int i=instart;
        for(;i<=inend;i++)
        {
            if(inorder[i] == postorder[postend]) break;
        }
        int leftsize = i-instart;
        int rightsize = inend-i;

        root.left = solve(inorder, postorder, instart, i-1, poststart, poststart+leftsize-1);
        root.right = solve(inorder, postorder, i+1, inend, postend-rightsize ,postend-1);
        
        return root;
    }
}