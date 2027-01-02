class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return countAtMost(arr, r) - countAtMost(arr, l - 1);
    }

    private int countAtMost(int[] arr, int bound) {
        int total = 0;
        int len = 0;

        for (int x : arr) {
            if (x <= bound) {
                len++;
                total += len;
            } else {
                len = 0;
            }
        }
        return total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna