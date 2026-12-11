class Solution {
    public int longestOnes(int[] nums, int k) {
        
        int left = 0;
        int zerocount = 0;
        int maxone = 0;

        for(int right=0; right<nums.length; right++){
            if(nums[right] == 0){
                zerocount++;
            }
            while(k < zerocount){
                if(nums[left] == 0){
                    zerocount--;
                }
                left++;
            }
            maxone = Math.max(maxone, right-left+1);
        }
        return maxone;
        
    }
}   