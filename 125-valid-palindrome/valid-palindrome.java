class Solution {
    public boolean isPalindrome(String s) {
        s= s.trim();
        int l =0;
        int r = s.length()-1;
        while(l<=r){
            char c1 = s.charAt(l);
            char c2 = s.charAt(r);
            if(!Character.isLetterOrDigit(c1)){
                l++;
                continue;
            }
            if(!Character.isLetterOrDigit(c2)){
                r--;
                continue;
            }
            if(Character.toLowerCase(c1)!=Character.toLowerCase(c2)){
                return false;
            }else{
                l++;
                r--;
            }
        }
        return true;
    }
}