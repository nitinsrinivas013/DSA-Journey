class Solution {
    public int singleNumber(int[] nums) {

        HashMap<Integer, Integer> mpp = new HashMap<>();

        for(int x : nums){
            mpp.put(x, mpp.getOrDefault(x, 0) + 1);
        }
        
        for(int key : mpp.keySet()){
            
            int value = mpp.get(key);
            if(value == 1){
                return key;
            }
        }
        return -1;
    }
}