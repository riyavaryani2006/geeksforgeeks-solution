import java.util.*;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        // Initialize every position 1..n as empty (value = 1)
        for (int i = 1; i <= n; i++) {
            bit[i] += 1;
            int next = i + (i & -i);
            if (next <= n) bit[next] += bit[i];
        }

        // Highest power of 2 <= n for binary lifting
        int maxBit = Integer.highestOneBit(n);
        int[] res = new int[n];
        int curRank = 0; // 0-based rank among currently empty slots

        for (int k = 1; k <= n; k++) {
            int rem = n - k + 1;
            int targetRank = (curRank + k) % rem; // 0-based index of empty slot
            int need = targetRank + 1;            // 1-based kth empty slot

            // Binary lifting to find the smallest index with prefix sum >= need
            int idx = 0;
            for (int step = maxBit; step > 0; step >>= 1) {
                int cand = idx + step;
                if (cand <= n && bit[cand] < need) {
                    need -= bit[cand];
                    idx = cand;
                }
            }
            idx++; // 1-based position of the chosen empty slot

            res[idx - 1] = k;

            // Mark idx as filled (-1)
            for (int i = idx; i <= n; i += i & -i) {
                bit[i] -= 1;
            }

            // Next empty slot starts at the same rank (since this one was removed)
            curRank = targetRank;
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int x : res) ans.add(x);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna