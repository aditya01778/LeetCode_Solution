import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= 1 << e[0];
        }

        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) continue; // unreachable state

            int position = Integer.bitCount(mask) + 1;
            int remaining = full & ~mask;

            while (remaining != 0) {
                int bit = remaining & -remaining;
                int v = Integer.numberOfTrailingZeros(bit);
                remaining -= bit;

                if ((prereq[v] & mask) == prereq[v]) {
                    int next = mask | bit;
                    dp[next] = Math.max(dp[next], dp[mask] + score[v] * position);
                }
            }
        }

        return dp[full];
    }
}
