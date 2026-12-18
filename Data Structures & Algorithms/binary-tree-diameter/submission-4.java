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
        int diameter = leftPart + rightPart;
        int maxPart = Math.max(leftPart, rightPart)+1;
        return Math.max(diameter, maxPart);
    }

    private int dfs(TreeNode root){
        if (root == null){
            return 0;
        }
        return Math.max(dfs(root.left),  dfs(root.right)) +1;
    }
}
