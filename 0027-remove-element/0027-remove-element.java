class Solution {
    public int removeElement(int[] nums, int val) {

        int size = nums.length;
        int replaceIndex = 0;

        for(int x : nums){
            if(x != val){
                int temp = x;
                x = nums[replaceIndex];
                nums[replaceIndex] = temp;
                replaceIndex++;
            }
        }
        return replaceIndex;
    }
}