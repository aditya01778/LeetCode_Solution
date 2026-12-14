class Solution {
    public int countPyramids(int[][] grid) {
        int total = count(grid);
        reverseRows(grid);
        total += count(grid);
        return total;
    }

    private int count(int[][] g) {
        int m = g.length, n = g[0].length;
        int[][] dp = new int[m][n];
        int res = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) continue;
                dp[i][j] = 1;
                if (i + 1 < m && j > 0 && j < n - 1) {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1],
                                   Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                }
                res += dp[i][j] - 1;
            }
        }
        return res;
    }

    private void reverseRows(int[][] g) {
        int l = 0, r = g.length - 1;
        while (l < r) {
            int[] tmp = g[l];
            g[l++] = g[r];
            g[r--] = tmp;
        }
    }
}