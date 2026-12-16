import java.util.*;

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int oddCount = 0;
        int startVertex = -1;
        int activeVertices = 0;

        for (int i = 0; i < n; i++) {
            int degree = adj.get(i).size();
            if (degree > 0) {
                activeVertices++;
                if (startVertex == -1) {
                    startVertex = i;
                }
            }
            if (degree % 2 != 0) {
                oddCount++;
            }
        }

        if (startVertex == -1) {
            return 2;
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(startVertex);
        visited[startVertex] = true;
        int visitedActive = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (adj.get(curr).size() > 0) {
                visitedActive++;
            }
            for (int neighbor : adj.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }

        // If any non-zero degree vertex is unreachable, no Eulerian path or circuit exists
        if (visitedActive != activeVertices) {
            return 0;
        }

        if (oddCount == 0) {
            return 2; // Eulerian Circuit
        } else if (oddCount == 2) {
            return 1; // Eulerian Path (not Circuit)
        } else {
            return 0; // Neither
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna