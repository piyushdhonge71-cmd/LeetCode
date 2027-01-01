class Solution {
    public int climbStairs(int n) {
        
        if(n == 1){
            return 1;
        }
        int[] dp = new int[n+1];

        dp[1] = 1;
        dp[2] = 2;

        // Tabulation: Build the solution from bottom to top
        for(int i=3; i<=n; i++){

            // We can reach stair i either:
            // 1. From stair i-1 by taking 1 step
            // 2. From stair i-2 by taking 2 steps, same steps only add 1 and 2
            dp[i] = dp[i-1] + dp[i-2];
        }
        // Return the total number of ways to reach the top
        return dp[n];
    }
}