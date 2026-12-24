class Solution {
    public int[] runningSum(int[] nums) {

        int size = nums.length;
        int prefixSum[] = new int[size];

        prefixSum[0] = nums[0];

        for(int i=1; i<size; i++){
            prefixSum[i] = prefixSum[i-1] + nums[i];
        }
        return prefixSum;
    }
}