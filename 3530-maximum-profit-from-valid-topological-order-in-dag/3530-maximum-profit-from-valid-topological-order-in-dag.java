import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int totalStates = 1 << n;
        int[] dp = new int[totalStates];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalStates; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                // Check if v is not yet visited AND all prerequisites of v are visited
                if ((mask & (1 << v)) == 0 && (mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | (1 << v);
                    int nextProfit = dp[mask] + score[v] * pos;
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }

        return dp[totalStates - 1];
    }
}
