class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> hm = new HashMap<>();

        int i = 0;
        int maxLength = 0;
        int maxFrequency = 0;

        for (int j = 0; j < s.length(); j++) {
            char c = s.charAt(j);

            hm.put(c, hm.getOrDefault(c, 0) + 1);

            maxFrequency = Math.max(maxFrequency, hm.get(c));

            while ((j - i + 1) - maxFrequency > k) {
                char left = s.charAt(i);
                hm.put(left, hm.get(left) - 1);
                i++;
            }

            maxLength = Math.max(maxLength, j - i + 1);
        }

        return maxLength;
    }
}