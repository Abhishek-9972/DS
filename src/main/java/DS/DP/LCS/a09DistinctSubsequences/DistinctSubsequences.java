package DS.DP.LCS.a09DistinctSubsequences;

/**
 * Time: O(m × n)
 * Space: O(m × n)
 */
public class DistinctSubsequences {

    public int numDistinct(String s, String t) {

        int m = s.length();
        int n = t.length();

        int[][] dp = new int[m + 1][n + 1];

        // Empty target can always be formed
        for (int i = 0; i <= m; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                // If characters match, consider both including and excluding the current source character; otherwise, skip it.
                if (s.charAt(i - 1) == t.charAt(j - 1)) {

                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];

                } else {

                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[m][n];
    }
}