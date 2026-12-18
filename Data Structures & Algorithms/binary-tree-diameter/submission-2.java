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
    public int diameterOfBinaryTree(TreeNode root) {
        int leftPart = dfs(root.left);
        int rightPart = dfs(root.right);
        int max = Math.max(leftPart + rightPart, leftPart);
        return  Math.max(max, rightPart);
    }

    private int dfs(TreeNode root){
        if (root == null){
            return 0;
        }
        return Math.max(dfs(root.left),  dfs(root.right)) +1;
    }
}
