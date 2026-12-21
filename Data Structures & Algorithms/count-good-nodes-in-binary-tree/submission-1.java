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
    public int goodNodes(TreeNode root) {
        return dfs(root, root.val)+1;
    }

    private int dfs(TreeNode root, int maxValue){
        int res = 0;
        if(root == null){
            return 0;
        }
        if(root.val > maxValue){
            maxValue = root.val;
            res++;
        }
        res += (dfs(root.left, maxValue) + dfs(root.right, maxValue) );

        return res;
    }
}
