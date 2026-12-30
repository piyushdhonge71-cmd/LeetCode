class Solution {
    public int minCost(int[] cost, int idx, int[] dp){
        
        // Base case: If we are at index 0 or 1
        if(idx == 0 || idx == 1){
            return cost[idx];
        }

        // If the result is already calculated,
        // return the stored value instead of calculating again.
        if(dp[idx] != -1){
            return dp[idx];
        }

        // Choose the path with minimum cost and add
        // the cost of the current step.
        dp[idx] = cost[idx] + Math.min(minCost(cost, idx-1, dp), minCost(cost, idx-2, dp));

        return dp[idx];
    }
    

    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        //return the minimum of both costs.
        return Math.min(minCost(cost, n-1, dp), minCost(cost, n-2, dp));       
    }
}