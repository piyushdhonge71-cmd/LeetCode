class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();

        for(int i=0; i<nums.length-2; i++){

            if(i > 0 && nums[i] == nums[i-1]){   // checking duplicate Elements
                continue;
            }

            int s = i+1;
            int e = nums.length-1;
            
            while(s < e){

                int sum = nums[i] + nums[s] + nums[e];
                if(sum < 0){
                    s++;
                }
                else if(sum > 0){
                    e--;
                }
                else{
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[s]);
                    list.add(nums[e]);
                    ans.add(list);
                    s++;
                    e--;

                    while(s < e && nums[s] == nums[s-1]){  // checking duplicate Elements
                        s++;
                    }
                    while(s < e && nums[e] == nums[e+1]){  // checking duplicate Elements
                        e--;
                    }
                }
                
            }
        }
        return ans;
    }
}