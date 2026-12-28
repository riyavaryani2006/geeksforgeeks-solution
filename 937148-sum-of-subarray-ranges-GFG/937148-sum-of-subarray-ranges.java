import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long sumMin = 0;
        long sumMax = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Contribution as subarray minimum
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : arr[i];
            while (!stack.isEmpty() && arr[stack.peek()] >= curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? (mid + 1) : (mid - stack.peek());
                int right = i - mid;
                sumMin += (long) arr[mid] * left * right;
            }
            stack.push(i);
        }

        stack.clear();

        // 2. Contribution as subarray maximum
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : arr[i];
            while (!stack.isEmpty() && arr[stack.peek()] <= curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? (mid + 1) : (mid - stack.peek());
                int right = i - mid;
                sumMax += (long) arr[mid] * left * right;
            }
            stack.push(i);
        }

        return (int) (sumMax - sumMin);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna