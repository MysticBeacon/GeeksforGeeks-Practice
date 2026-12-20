class Solution {
    public int longCommSubstr(String s1, String s2) {
        if (s1 == null || s2 == null || s1.isEmpty() || s2.isEmpty()) {
            return 0;
        }

        // Ensure s2 is the shorter string to minimize space usage
        if (s1.length() < s2.length()) {
            String temp = s1;
            s1 = s2;
            s2 = temp;
        }

        int n = s1.length();
        int m = s2.length();
        int[] dp = new int[m + 1];
        int maxLen = 0;

        for (int i = 1; i <= n; i++) {
            char c1 = s1.charAt(i - 1);
            // Traverse backwards so dp[j - 1] still holds the value from the previous row
            for (int j = m; j >= 1; j--) {
                if (c1 == s2.charAt(j - 1)) {
                    dp[j] = dp[j - 1] + 1;
                    if (dp[j] > maxLen) {
                        maxLen = dp[j];
                    }
                } else {
                    dp[j] = 0;
                }
            }
        }

        return maxLen;
    }
}