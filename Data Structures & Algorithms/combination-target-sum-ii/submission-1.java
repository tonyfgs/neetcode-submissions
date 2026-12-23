class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        List<Integer> subSum =  new ArrayList<>();
        dfs(candidates,0, target, result,subSum);

        return result;
    }


    private void dfs(int[] candidates, int index, int target,List<List<Integer>> result,List<Integer> subSum){
  
        if(target == 0){
            result.add(new ArrayList<>(subSum));
            return;
        }
        if(candidates.length <= index){
            return;
        }


        if(target > 0){
            for(int i = index; i <candidates.length;i++ ){
                if(i > index && candidates[i] == candidates[i - 1]){
                    continue;
                }
                subSum.add( candidates[i]);
                dfs(candidates,i+1,  target - candidates[i], result, subSum);
                subSum.removeLast();
            }
            
        }

        
    }
}
