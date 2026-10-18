class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //for each number check if it's stored as a key in a hashmap
        // if it is increment the freq by 1 if not add it  with freq of 1
        // make an array list with collection of 
        
        // to sort hashmap by keys, put the keyset into array list
        // then sort the array list by value 
        // ArrayList<Integers> keys = new ArrayList<>(map.keySet());
        // keys.sort((a,b) -> Integer.compare(map.get(a),map.get(b))); 
        //int[] result = topK.stream().mapToInt(Integer::intValue).toArray(); 
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            if(!map.containsKey(i)){
                map.put(i,0);
            }
            map.put(i,map.get(i)+1);
        }
        ArrayList<Integer> keys = new ArrayList<>(map.keySet());
        //sorting the list of values 
        keys.sort((a,b) -> Integer.compare(map.get(b),map.get(a)));

        List<Integer> topK = keys.subList(0,k);        
        int[] result = topK.stream().mapToInt(Integer::intValue).toArray();
        return result;
    }
}
