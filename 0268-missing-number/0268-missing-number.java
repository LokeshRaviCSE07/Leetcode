class Solution {
    public int missingNumber(int[] nums) {
        int sum = 0 ; 
        for(int i : nums){
            sum += i ;
        }
        int actualsum = (nums.length *(nums.length + 1)) / 2 ; 
        return actualsum - sum ; 
        
    }
}