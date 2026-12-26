class Solution {
    public void moveZeroes(int[] nums) {

        int lastZeroIndex = 0;

        for(int x : nums){
            if(x != 0){
                int temp = x;
                x = nums[lastZeroIndex];
                nums[lastZeroIndex] = temp;
                lastZeroIndex++;
            }
        }
        for(int i=lastZeroIndex; i<nums.length; i++){
            nums[i] = 0;
        }
    }
}