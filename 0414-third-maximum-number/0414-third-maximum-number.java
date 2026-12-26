class Solution {
    public int thirdMax(int[] nums) {

        long firstMax = Long.MIN_VALUE;
        long secondMax = Long.MIN_VALUE;
        long thirdMax = Long.MIN_VALUE;

        for(int x : nums){
            if(x == firstMax || x == secondMax || x == thirdMax){
                continue;
            }
            if(x > firstMax){
                thirdMax = secondMax;
                secondMax = firstMax;
                firstMax = x;
            }
            else if(x > secondMax && x != firstMax){
                thirdMax = secondMax;
                secondMax = x;
            }
            else if(x > thirdMax && x != secondMax){
                thirdMax = x;
            }
        }
        if(thirdMax == Long.MIN_VALUE){
            return (int)firstMax;
        }
        return (int)thirdMax;   
    }
}