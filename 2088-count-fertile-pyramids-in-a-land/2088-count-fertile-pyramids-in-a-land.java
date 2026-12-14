class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        
        return count(grid, m, n, true) + count(grid, m, n, false);
    }

    private int count(int[][] grid, int m, int n, boolean regular) {
        int[] dp = new int[n];
        int ans = 0;

        int startRow = regular ? m - 1 : 0;
        int endRow = regular ? -1 : m;
        int step = regular ? -1 : 1;

        for (int i = startRow; i != endRow; i += step) {
            int[] nextDp = new int[n];
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i == startRow || j == 0 || j == n - 1) {
                        nextDp[j] = 1;
                    } else {
                        nextDp[j] = 1 + Math.min(dp[j - 1], Math.min(dp[j], dp[j + 1]));
                    }
                    ans += nextDp[j] - 1;
                }
            }
            dp = nextDp;
        }

        return ans;
    }
}
