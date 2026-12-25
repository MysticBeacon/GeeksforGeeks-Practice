class Solution {
    private static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] dp = new long[n + 1];

        // Compute F(k) as the product of the first k terms
        long product = 1;
        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
            product = (product * dp[i]) % MOD;
        }
        dp[k] = product;

        // Compute F(i) for i > k using sliding window with modular inverse
        for (int i = k + 1; i <= n; i++) {
            long prevSq = (dp[i - 1] * dp[i - 1]) % MOD;
            long invDrop = modPow(dp[i - k - 1], MOD - 2);
            dp[i] = (prevSq * invDrop) % MOD;
        }

        return (int) dp[n];
    }

    // Binary exponentiation for (base^exp) % MOD
    private long modPow(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return result;
    }
}