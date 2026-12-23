import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        Deque<Integer> dq = new ArrayDeque<>();

        for (int x : arr) {
            if (dq.isEmpty() || x >= dq.peekFirst()) {
                dq.addFirst(x);
            } else {
                dq.addLast(x);
            }
        }

        return new ArrayList<>(dq);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna