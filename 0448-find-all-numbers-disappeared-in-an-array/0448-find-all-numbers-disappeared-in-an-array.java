class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList<Integer>  result = new ArrayList<>() ; 
        int[] seen = new int[nums.length+1] ;
        for(int i : nums){
            seen[i] += 1 ; 
        }
        for(int i= 1 ; i<nums.length+1 ; i++){
            if(seen[i] == 0){
                result.add(i);
            }
        }
        return result ; 
        
    }
}