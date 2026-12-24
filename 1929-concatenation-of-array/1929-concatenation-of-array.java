class Solution {
    public int[] getConcatenation(int[] nums) {

        int size = nums.length;

        int answerArray[] = new int[2*size];

        
        for(int i=0; i < size; i++){
            answerArray[i] = nums[i];
            answerArray[i + size] = nums[i];
        }
        return answerArray;
    }
}