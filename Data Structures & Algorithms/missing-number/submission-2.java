class Solution {
    public int missingNumber(int[] nums) {
        int reference = nums[0];
        int result = 0;
        Arrays.sort(nums);
        for(int i =0; i< nums.length;i++){
            if(reference != nums[i]){
                return i;
            }
            reference ++;
            
        }

        return result;
    }
}
