class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int[] arr = new int[nums.length +1 ];
        int c = 0 ; 
        int index = 0 ;
        for (int i = 0 ; i < nums.length ; i++){
            if(nums[i] == 1){
                c += 1 ; 
            }
            else{
                arr[index] = c ; 
                c = 0 ;
                index++ ;
            }
        }
        arr[index] = c  ; 
        int m = 0 ; 
        for(int j = 0;j<arr.length;j++){
            if (arr[j] > m ){
                m = arr[j] ; 
            }
        }
        return m ; 
        
    }
}