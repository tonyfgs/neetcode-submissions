class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        List<Integer> sub = new ArrayList<>();

        dfs(nums, 0, sub, res);
        return res;

    }

    private void dfs(int[] nums, int index, List<Integer> sub, List<List<Integer>> res){
        if(nums.length <= index){
            res.add(new ArrayList<>(sub));
            return;
        }

        sub.add(nums[index]);
        
        dfs(nums, index+1, sub, res);
        sub.removeLast();
        dfs(nums, index+1, sub, res);
    }
}
