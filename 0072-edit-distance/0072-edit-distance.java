class Solution {
    public int minDistance(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        if (m == 0) return n;
        if (n == 0) return m;
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (s1.charAt(i) == s2.charAt(j)) {
                    dp[i][j] = (i >= 1 && j >= 1) ? dp[i - 1][j - 1] : i + j;
                } else {
                    int replace = 1 + ((i >= 1 && j >= 1) ? dp[i - 1][j - 1] : i + j);
                    int remove  = 1 + ((i >= 1) ? dp[i - 1][j] : j + 1);
                    int insert  = 1 + ((j >= 1) ? dp[i][j - 1] : i + 1);
                    dp[i][j] = Math.min(replace, Math.min(remove, insert));
                }
            }
        }
        return dp[m - 1][n - 1];
    }
}
