class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] result = new int[nums.length + nums.length];
        int index = 0 ; 
        for (int element : nums){
            result[index++] = element ; 
        }
        for(int element2 : nums){
            result[index++] = element2; 

        }
        return result ; 

        
    }
}