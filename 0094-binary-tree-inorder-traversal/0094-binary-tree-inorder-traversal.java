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
    public List<Integer> inorderTraversal(TreeNode root) {
        return fun(root);
    }

    public List<Integer> fun(TreeNode node)
    {
        ArrayList<Integer> arr = new ArrayList<>();
        if(node==null) return arr;
        arr.addAll(fun(node.left));
        arr.add(node.val);
        arr.addAll(fun(node.right));
        return arr;
    }
}