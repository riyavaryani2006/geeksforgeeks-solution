import java.util.HashMap;
import java.util.Map;

class Solution {
    public int minSubsets(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        int maxFreq = 0;

        for (int x : arr) {
            int count = freq.getOrDefault(x, 0) + 1;
            freq.put(x, count);
            if (count > maxFreq) {
                maxFreq = count;
            }
        }

        return maxFreq;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna