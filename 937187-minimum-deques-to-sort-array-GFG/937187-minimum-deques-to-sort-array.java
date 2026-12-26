import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        // Sort by value
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        // Greedy partition of original indices into minimum V-shaped (decreasing then increasing) segments
        int deques = 0;
        int i = 0;
        while (i < n) {
            deques++;
            // Strictly decreasing part (pushed to front)
            while (i + 1 < n && pairs[i + 1][1] < pairs[i][1]) {
                i++;
            }
            // Strictly increasing part (pushed to back)
            while (i + 1 < n && pairs[i + 1][1] > pairs[i][1]) {
                i++;
            }
            i++;
        }

        return deques;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna