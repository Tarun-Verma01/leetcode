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
    public int maxDepth(TreeNode root) {
        int count=0;
        int n = fun(root,count);

        return n;
    }

    public int fun(TreeNode node, int count){
        if(node == null) {
            return count;
        }

        count++;

        int a = fun(node.left, count);
        int b = fun(node.right, count);

        if(a > b) return a;
        return b;

    }
}