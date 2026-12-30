import java.util.Arrays;

class Solution {
    public int minTime(int[] times) {
        int n = times.length;
        Arrays.sort(times);

        if (n == 1) return times[0];
        if (n == 2) return times[1];

        int total = 0;
        int i = n - 1;

        while (i >= 3) {
            int strategyA = times[i] + 2 * times[0] + times[i - 1];
            int strategyB = times[i] + 2 * times[1] + times[0];
            total += Math.min(strategyA, strategyB);
            i -= 2;
        }

        if (i == 2) {
            total += times[0] + times[1] + times[2];
        } else if (i == 1) {
            total += times[1];
        } else {
            total += times[0];
        }

        return total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna