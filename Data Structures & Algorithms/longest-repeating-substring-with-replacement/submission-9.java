class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> hm = new HashMap<>();
        int maxLength = 0;
        int i = 0;
        int j = 0;
        int maxFrequency = 0;
        while(j < s.length()){
            hm.put(s.charAt(j),hm.getOrDefault(s.charAt(j),0)+1);
            maxFrequency = Math.max(maxFrequency,hm.get(s.charAt(j)));
            int windowSize = j-i+1;
            while(windowSize - maxFrequency > k){
                hm.put(s.charAt(i),hm.get(s.charAt(i))-1);
                i++;
                windowSize = j-i+1;
            }
            maxLength = Math.max(maxLength,windowSize);
            j++;
        }
        return maxLength;
    }
}
