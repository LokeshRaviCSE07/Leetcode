class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] result = new int[2] ;
        int[] seen = new int[nums.length+1];
        for(int i : nums){
            seen[i] += 1 ; 
        }
        for(int i = 1 ; i < nums.length+1; i++){
            if(seen[i] > 1){
                result[0] = i ;
            }
            if(seen[i] == 0){
                result[1] = i ;
            }
        }
        return result ; 
        
    }
}