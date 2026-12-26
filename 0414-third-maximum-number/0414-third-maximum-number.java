class Solution {
    public int thirdMax(int[] nums) {

        Arrays.sort(nums);
        int size = nums.length;

        int left = 0;
        int right = size-1;

        while(left <= right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        

        int numOfUniqueElementsCounted = 1;
        for(int i=1; i<size; i++){

            if(numOfUniqueElementsCounted == 3){
                return nums[i-1];
            }

            if(nums[i] != nums[i-1]){
                numOfUniqueElementsCounted++;
            }
        }

        return (numOfUniqueElementsCounted == 3 ? nums[size-1] : nums[0]);
          
    }
}