class Solution {
    public boolean isAnagram(String s, String t) {
        int sl = s.length() ; 
        int tl = t.length() ; 
        if (sl != tl ){
            return false ; 

        }
        int[] arr = new int[26];
        for (int i = 0 ; i < sl ; i++){
            arr[s.charAt(i)-'a']++;
        }
        for(int j = 0 ; j < tl ;j++){
            arr[t.charAt(j)-'a']-- ; 
        }
        
        for (int z = 0 ; z < arr.length ; z++){
            if (arr[z] != 0){
                return false ; 
            }
        }
        return true ; 

        
        
        
    }
}