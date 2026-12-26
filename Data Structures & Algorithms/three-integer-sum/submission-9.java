class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int i; 
        int j;
        int k = 0;

        Arrays.sort(nums);
        while(k < nums.length-2){
            while(k>0 && nums[k-1] == nums[k] && k< nums.length-1){
                k++;
            }
            i = k+1;
            j = nums.length-1;
            while(i < j){
                int sum = nums[i] + nums[j] + nums [k];
                if(sum > 0){
                    j--;
                    //why dont we put while in where to check dupes
                }else if (sum < 0){
                    i++;
                }else{
                    List<Integer> ans = new ArrayList<>();
                    ans.add(nums[i]);
                    ans.add(nums[j]);
                    ans.add(nums[k]);
                    result.add(ans);
                    i++;
                    j--;
                    while(i>0 && nums[i] == nums[i-1] && i<j){
                        i++;
                    }
                    while(nums[j] == nums[j+1] && i<j){
                        j--;
                    }
                }
                
            }
            k++;
        }
        return result;
    }
}
