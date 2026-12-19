import java.util.Arrays;

class Solution {
    public int getMinDiff(int[] arr, int k) {
        int n = arr.length;
        if (n <= 1) return 0;

        Arrays.sort(arr);
        int ans = arr[n - 1] - arr[0];

        for (int i = 0; i < n - 1; i++) {
            if (arr[i + 1] - k < 0) continue;

            int smallest = Math.min(arr[0] + k, arr[i + 1] - k);
            int largest = Math.max(arr[i] + k, arr[n - 1] - k);
            ans = Math.min(ans, largest - smallest);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna