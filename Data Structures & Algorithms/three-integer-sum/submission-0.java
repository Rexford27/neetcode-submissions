class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        int t = 0;
        int l = t+1;
        int r = nums.length-1;

        while(t < nums.length-2){

            while(t>0 && t < nums.length-2 && nums[t-1] == nums[t]){
               t++;
            }

           if(t >= nums.length-2){
               break;
           }

           l = t+1;
            r = nums.length-1;

            while(l<r){
                if(nums[l]+nums[r]+nums[t] > 0){
                    r--;
                }
                else if(nums[l]+nums[r]+nums[t] < 0){
                    l++;
                }
                else{
                    List<Integer> ans = new ArrayList<>();

                   ans.add(nums[t]);
                    ans.add(nums[l]);
                    ans.add(nums[r]);

                    result.add(ans);
                    r--;
                    l++;

                    while(l < r && nums[r+1] == nums[r]){
                        r--;
                    }

                    while(l < r && nums[l-1] == nums[l]){
                        l++;
                    }
                }
            }
            t++;
        }
        return result;
    }
}