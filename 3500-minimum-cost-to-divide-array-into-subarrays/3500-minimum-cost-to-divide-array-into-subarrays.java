class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        
        long totalCostSum = prefCost[n];
        long[] dp = new long[n + 1];
        
        for (int r = 1; r <= n; r++) {
            dp[r] = Long.MAX_VALUE;
            for (int l = 0; l < r; l++) {
                long subarrayCostSum = prefCost[r] - prefCost[l];
                long suffixCostSum = totalCostSum - prefCost[l];
                
                long currentCost = dp[l] + prefNums[r] * subarrayCostSum + (long) k * suffixCostSum;
                if (currentCost < dp[r]) {
                    dp[r] = currentCost;
                }
            }
        }
        
        return dp[n];
    }
}
