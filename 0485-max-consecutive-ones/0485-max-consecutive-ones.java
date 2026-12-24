class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int maxLen = 0;
        int j = 0;

        for(int x : nums){
            if(x != 1){
                maxLen = Math.max(maxLen, j);
                j = 0;
                continue;
            }
            j++;
        }
        return Math.max(maxLen,j);
    }
}