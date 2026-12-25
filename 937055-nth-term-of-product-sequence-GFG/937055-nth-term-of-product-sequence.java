class Solution {
    private static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] f = new long[n + 1];

        long prod = 1L;
        int zeroCount = 0;

        for (int i = 0; i < k && i <= n; i++) {
            long val = arr[i] % MOD;
            f[i] = val;
            if (val == 0L) {
                zeroCount++;
            } else {
                prod = (prod * val) % MOD;
            }
        }

        if (n < k) {
            return (int) f[n];
        }

        for (int i = k; i <= n; i++) {
            long current = (zeroCount > 0) ? 0L : prod;
            f[i] = current;

            // Include f[i] in the rolling window
            if (current == 0L) {
                zeroCount++;
            } else {
                prod = (prod * current) % MOD;
            }

            // Remove f[i - k] from the rolling window
            long outgoing = f[i - k];
            if (outgoing == 0L) {
                zeroCount--;
            } else {
                prod = (prod * modPow(outgoing, MOD - 2, MOD)) % MOD;
            }
        }

        return (int) f[n];
    }

    private long modPow(long base, long exp, long mod) {
        long result = 1L;
        base %= mod;
        while (exp > 0L) {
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