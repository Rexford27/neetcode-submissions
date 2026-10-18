class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //for every word in strings sort in acending order
        //if anagram  oter words will be sorted the same way 
        // we keep track of the sorted letters and add words that contain those
        //those letters to a list 

        HashMap<String,List<String>> map = new HashMap<>();

        for(String word : strs){
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<String>());
            }
            map.get(key).add(word);
           // map.put(key,map.get(key).add(word)); explain whats wrong with that

        }
        return new ArrayList<>(map.values());
        // return new ArrayList<String>(map.values()); whats wrong with this?
    }
}
