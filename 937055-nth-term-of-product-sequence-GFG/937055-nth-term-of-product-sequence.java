class Solution {
    private static final long MOD = 1_000_000_007L;
    private static final long PHI_MOD = MOD - 1; // 1_000_000_006L (MOD is prime)

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) {
            return (int) (arr[n] % MOD);
        }

        // Rolling exponent vectors in a circular buffer of size k:
        // expVec[i % k][j] = exponent of arr[j] in F(i)
        long[][] expVec = new long[k][k];
        long[] windowSum = new long[k];

        for (int j = 0; j < k; j++) {
            expVec[j][j] = 1L;
            windowSum[j] = 1L; // F(k) uses each arr[j] once
        }

        long[] current = new long[k];
        for (int i = k; i <= n; i++) {
            int oldestIdx = i % k;
            for (int j = 0; j < k; j++) {
                long val = windowSum[j];
                current[j] = val;
                // Remove F(i - k)'s contribution and add F(i)'s contribution
                windowSum[j] = (windowSum[j] - expVec[oldestIdx][j] + val) % PHI_MOD;
                if (windowSum[j] < 0) {
                    windowSum[j] += PHI_MOD;
                }
                expVec[oldestIdx][j] = val;
            }
        }

        long ans = 1L;
        for (int j = 0; j < k; j++) {
            long base = arr[j] % MOD;
            long exp = current[j];
            if (exp == 0L && base == 0L) {
                continue;
            }
            ans = (ans * modPow(base, exp, MOD)) % MOD;
        }

        return (int) ans;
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