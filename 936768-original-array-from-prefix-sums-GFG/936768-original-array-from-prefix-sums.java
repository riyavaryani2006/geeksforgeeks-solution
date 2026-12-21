import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        ArrayList<Integer> result = new ArrayList<>(presum.length);
        if (presum.length == 0) {
            return result;
        }

        result.add(presum[0]);
        for (int i = 1; i < presum.length; i++) {
            result.add(presum[i] - presum[i - 1]);
        }
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna