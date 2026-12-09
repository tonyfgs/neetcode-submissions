class Solution {
    public int missingNumber(int[] nums) {

        Arrays.sort(nums);
        int reference = nums[0];
        for(int i =0; i< nums.length;i++){
            if(reference != nums[i]){
                return i;
            }
            reference ++;
            
        }

        return nums.length;
    }
}
