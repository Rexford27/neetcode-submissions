class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]","");
        s = s.toLowerCase();
        int r = s.length()-1;
        int l = 0;
        while(l < r){
            if(s.charAt(r) == (s.charAt(l))){
                r--;
                l++;
            }else{
                return false;
            }
        }
        return true;

    }
}
