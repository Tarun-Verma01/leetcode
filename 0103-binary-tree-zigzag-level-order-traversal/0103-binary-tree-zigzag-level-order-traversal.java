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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> res = new ArrayList<>();
        if(root == null) return res;

        boolean zig = true;
        q.offer(root);
        while(!q.isEmpty())
        {
            int levelsize = q.size();
            List<Integer> arr = new ArrayList<>();

            while(levelsize != 0)
            {
                TreeNode temp = q.poll();
                if(zig)
                {
                    arr.add(temp.val);
                }
                else
                {
                    arr.add(0,temp.val);
                }

                if(temp.left!=null) q.offer(temp.left);
                if(temp.right!=null) q.offer(temp.right);

                levelsize--;
            }
            res.add(arr);
            zig = !zig;
        }

        return res;
    }
}