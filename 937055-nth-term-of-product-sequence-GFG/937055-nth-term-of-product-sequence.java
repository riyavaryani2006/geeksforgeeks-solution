class Solution {
    private static final long MOD = 1_000_000_007L;
    private static final long PHI_MOD = MOD - 1; // Euler's totient for prime MOD

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) {
            return (int) (arr[n] % MOD);
        }

    
        long[] f = new long[n + 1];
        for (int i = 0; i < k; i++) {
            f[i] = arr[i] % MOD;
        }
        long[][] dp = new long[k][n + 1];
        for (int j = 0; j < k; j++) {
            dp[j][j] = 1;
        }

        for (int i = k; i <= n; i++) {
            for (int j = 0; j < k; j++) {
                long sum = 0;
                for (int t = 1; t <= k; t++) {
                    sum = (sum + dp[j][i - t]) % PHI_MOD;
                }
                dp[j][i] = sum;
            }
        }

        long ans = 1;
        for (int j = 0; j < k; j++) {
            long base = arr[j] % MOD;
            long exp = dp[j][n];
            if (exp == 0 && base == 0) {
                continue;
            }
            ans = (ans * modPow(base, exp, MOD)) % MOD;
        }

        return (int) ans;
    }

    private long modPow(long base, long exp, long mod) {
        long result = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna