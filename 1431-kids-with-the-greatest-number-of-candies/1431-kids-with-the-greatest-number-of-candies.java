class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        ArrayList<Boolean> list = new ArrayList<>();

        int size = candies.length;
        int largest = Integer.MIN_VALUE;

        for(int x : candies){
            if(x > largest){
                largest = x;
            }
        }

        for(int i=0; i<size; i++){
            list.add((candies[i] + extraCandies) >= largest);
        }
        return list;
    }
}