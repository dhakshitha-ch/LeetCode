
class Solution {

    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        return solve(grid, m, n) + solveReverse(grid, m, n);
    }

    // Count normal pyramids
    public int solve(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int ans = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    dp[i][j] = 1;

                    if (i + 1 < m && j > 0 && j < n - 1) {
                        dp[i][j] += Math.min(
                            dp[i + 1][j - 1],
                            Math.min(
                                dp[i + 1][j],
                                dp[i + 1][j + 1]
                            )
                        );
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }

    // Count inverse pyramids
    public int solveReverse(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int ans = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    dp[i][j] = 1;

                    if (i > 0 && j > 0 && j < n - 1) {
                        dp[i][j] += Math.min(
                            dp[i - 1][j - 1],
                            Math.min(
                                dp[i - 1][j],
                                dp[i - 1][j + 1]
                            )
                        );
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}
