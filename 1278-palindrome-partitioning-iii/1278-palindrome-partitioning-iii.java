class Solution {
    public int palindromePartition(String s, int k) {
        int n = s.length();

        int[][] cost = new int[n][n];

        // Step 1: Precompute palindrome costs
        for (int len = 2; len <= n; len++) {

            for (int i = 0; i + len <= n; i++) {

                int j = i + len - 1;

                cost[i][j] =
                    (s.charAt(i) == s.charAt(j)) ? 0 : 1;

                if (i + 1 < j) {
                    // Cost for inner substring
                    // plus mismatch at current ends
                    cost[i][j] =
                        cost[i + 1][j - 1] +
                        (s.charAt(i) == s.charAt(j) ? 0 : 1);
                }
            }
        }

        // Step 2: DP initialization
        int INF = 1000000;

        int[][] dp = new int[n + 1][k + 1];

        for (int i = 0; i <= n; i++) {
            java.util.Arrays.fill(dp[i], INF);
        }

        dp[0][0] = 0;

        // Step 3: DP transitions
        for (int parts = 1; parts <= k; parts++) {

            for (int i = parts; i <= n; i++) {

                for (int j = parts - 1; j < i; j++) {

                    dp[i][parts] = Math.min(
                        dp[i][parts],
                        dp[j][parts - 1] + cost[j][i - 1]
                    );
                }
            }
        }

        return dp[n][k];
    }
}