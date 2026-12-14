
class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + count(reverse(grid));
    }

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                } 
                else if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                } 
                else {
                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j],
                        Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1])
                    );
                }

                ans += Math.max(0, dp[i][j] - 1);
            }
        }

        return ans;
    }

    private int[][] reverse(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] rev = new int[m][n];

        for (int i = 0; i < m; i++) {
            rev[i] = grid[m - 1 - i].clone();
        }

        return rev;
    }
}
