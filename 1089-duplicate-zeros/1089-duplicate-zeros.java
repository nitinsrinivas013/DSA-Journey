class Solution {
    public void duplicateZeros(int[] arr) {
        
        int countZeroes = 0;
        int size = arr.length;
        for(int x : arr){
            if(x == 0){
                countZeroes++;
            }
        }
        int j = size + countZeroes - 1;

        for(int i = size-1; i>=0; i--){
            if(j < size){
                arr[j] = arr[i];
            }
            if(arr[i] == 0){
                j--;
                if(j < size){
                    arr[j] = 0;
                }
            }
            j--;
        }
    }
}