class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = (1 << n) - 1;
        long[] dp = new long[1 << n];
        java.util.Arrays.fill(dp, Long.MIN_VALUE / 4);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 && (mask & prereqMask[v]) == prereqMask[v]) {
                    int next = mask | (1 << v);
                    dp[next] = Math.max(dp[next], dp[mask] + (long) score[v] * pos);
                }
            }
        }
        return (int) dp[fullMask];
    }
}