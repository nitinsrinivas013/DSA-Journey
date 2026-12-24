class Solution {
    public int[] getConcatenation(int[] nums) {

        int size = nums.length;

        int answerArray[] = new int[2*size];

        
        for(int i=0; i < 2*size; i++){
            int j = i % size;
            answerArray[i] = nums[j];
        }
        return answerArray;
    }
}