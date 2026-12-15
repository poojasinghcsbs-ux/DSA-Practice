class Solution {
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        Boolean[][] dp = new Boolean[n + 1][m + 1];
        return solve(0, 0, s, p, dp);
    }
    public boolean solve(int i, int j, String s, String p, Boolean[][] dp) {
        if (j == p.length()) {
            return i == s.length();
        }
        if (dp[i][j] != null) {
            return dp[i][j];
        }
        boolean firstMatch = (i < s.length() &&
                (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.'));
        boolean ans;
        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            ans = solve(i, j + 2, s, p, dp) ||
                  (firstMatch && solve(i + 1, j, s, p, dp));
        } else {
            ans = firstMatch && solve(i + 1, j + 1, s, p, dp);
        }
        return dp[i][j] = ans;
    }
}
   