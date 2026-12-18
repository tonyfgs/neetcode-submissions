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
    public boolean isBalanced(TreeNode root) {
        if(root == null){
            return true;
        }

        return dfs(root) != -1;
    }

    private int dfs(TreeNode root){
        if(root == null){
            return 0;
        }
        
        int resLeft = dfs(root.left);
        if (resLeft == -1) return resLeft;

        int resRight = dfs(root.right);
        if (resRight == -1) return resRight;

        if (Math.abs(resLeft - resRight) > 1){
            return -1;
        }

        return Math.max(resLeft, resRight)+1;
    }


}
