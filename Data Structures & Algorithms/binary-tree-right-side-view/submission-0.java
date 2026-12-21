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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        result = dfs(result, root, 0);
        return result;
    }

    private List<Integer> dfs(List<Integer> result, TreeNode root, int depth){
        if(root == null){
            return result;
        }

        if(result.size() == depth){
            result.add(root.val);
        }
        depth++;

        dfs(result, root.right,depth);
        dfs(result, root.left, depth);
        return result;
    }


}
