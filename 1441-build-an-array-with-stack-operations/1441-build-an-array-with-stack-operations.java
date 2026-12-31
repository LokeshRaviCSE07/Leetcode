class Solution {
    public List<String> buildArray(int[] target, int n) {
        ArrayList<String> result = new ArrayList<>();
        int[] seen = new int[n+1] ; 
        for(int i : target){
            seen[i] += 1 ; 
        }
        int c = 0  ;
        for(int i = 1 ; i < target[target.length-1] ; i++){
            if(seen[i] != 0){
                c += 1 ; 
            }
            else if(seen[i] == 0){
                c += 2 ;
            }
        }
        for(int i = 1 ; i < n+1 ; i++){
            if(result.size() < c){
                if(seen[i] != 0){
                    result.add("Push") ;
                }
                else if(seen[i] == 0){
                    result.add("Push") ;
                    result.add("Pop");
                }
            }
            else{
                break ; 
            }
        }
        result.add("Push");

        return result ; 

    }
}