class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int count = 0;
        int j = 0;
        int maxLen = 0;

        for(int x : nums){
            if(x == 1){
                count++;
            }
            else{
                maxLen = Math.max(count, maxLen);
                count = 0;
            }
        }
        return Math.max(count, maxLen);
    }
}