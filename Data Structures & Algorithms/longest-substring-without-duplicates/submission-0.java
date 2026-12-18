class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        HashSet<Character> hs = new HashSet<>();
        int maxLength = 0;
        int i =0;
        int j = 0;

        while(j < s.length()){
            while(hs.contains(s.charAt(j))){
                hs.remove(s.charAt(i));
                i++;
            }
            
            
            int length = j-i + 1;
            maxLength = Math.max(maxLength, length);
            hs.add(s.charAt(j));
            j++;
        }
        return maxLength;
    }
}
