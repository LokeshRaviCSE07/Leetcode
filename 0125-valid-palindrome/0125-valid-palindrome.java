class Solution {
    public boolean isPalindrome(String s) {
        String lower  = s.toLowerCase(); 
        int l = 0 ;
        int r = s.length() -1 ;
        while (l<r){
            if (Character.isLetterOrDigit(lower.charAt(l)) != true){
                l++ ; 

            }
            else if (Character.isLetterOrDigit(lower.charAt(r)) != true){
                r-- ; 
            }
            else{
                if (lower.charAt(l) == lower.charAt(r)){
                    l++ ; 
                    r-- ; 

                }
                else {
                    return false ;
                }
            }

        }
        return true ; 
        
    }
}