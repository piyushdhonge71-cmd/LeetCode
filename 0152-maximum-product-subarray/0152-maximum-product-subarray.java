class Solution {
    public int maxProduct(int[] nums) {
        int prefixSum = 1;
        int suffixSum = 1;
        int max = nums[0];

        for(int i=0; i<nums.length; i++){

            prefixSum = prefixSum * nums[i];

            suffixSum = suffixSum * nums[nums.length-1-i];

            // Update maximum BEFORE resetting at zero
            max = Math.max(max, Math.max(prefixSum, suffixSum));

            if(nums[i] == 0){
                prefixSum = 1;
            }
            
            if(nums[nums.length-1-i] == 0){
                suffixSum = 1;
            }
            
        }
        return max;
    }
}