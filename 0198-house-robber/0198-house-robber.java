class Solution {
    public int rob(int[] nums) {
        // Tabulation

        int n = nums.length;

        //base case 
        if(n == 1){
            return nums[0];
        }
        
        int[] dp = new int[n];

        // Maximum money that can be robbed from the first house
        dp[0] = nums[0];

        // Maximum money from the first two houses
        dp[1] = Math.max(nums[0], nums[1]);

        // Calculate maximum money for each house
        for(int i=2; i<n; i++){

            // Option 1: Rob the current house and skip the previous house
            // Option 2: Skip the current house and take the previous maximum
            dp[i] = Math.max(nums[i] + dp[i-2], dp[i-1]);
        }

        // Return the maximum money that can be robbed from all houses
        return dp[n-1];
    }
}