class Solution {
    public int missingNumber(int[] nums) {
        int reference = nums[0];
        int result = 0;
        for(int i =0; i< nums.length;i++){
            if(reference != nums[i]){
                result++;
                reference =  nums[i];
            }
            else {
                reference ++;
            }
        }

        return result;
    }
}
