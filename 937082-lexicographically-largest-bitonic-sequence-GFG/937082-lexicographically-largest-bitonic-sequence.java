import java.util.*;

class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        int span = r - l; // max steps down from r within [l, r]

        int p = Math.min(n - 2, span);
        int minPForSuffix = (n - 1) - span;

        if (minPForSuffix > p || p < 1) {
            return new int[]{-1};
        }

        int peakIdx = Math.max(1, minPForSuffix);
        if (peakIdx > n - 2 || peakIdx > span) {
            return new int[]{-1};
        }

        int[] ans = new int[n];
        ans[peakIdx] = r;

     
        for (int i = peakIdx - 1; i >= 0; i--) {
            ans[i] = ans[i + 1] - 1;
            if (ans[i] < l) return new int[]{-1};
        }

      
        for (int i = peakIdx + 1; i < n; i++) {
            ans[i] = ans[i - 1] - 1;
            if (ans[i] < l) return new int[]{-1};
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna