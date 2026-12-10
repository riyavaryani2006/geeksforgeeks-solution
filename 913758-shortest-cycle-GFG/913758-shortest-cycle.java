import java.util.*;

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int start = 0; start < V; start++) {
            int[] dist = new int[V];
            int[] parent = new int[V];
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> queue = new ArrayDeque<>();
            dist[start] = 0;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int u = queue.poll();

                // Prune if even a full cycle from u cannot beat current best
                if (2 * dist[u] + 1 >= ans) {
                    continue;
                }

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        queue.offer(v);
                    } else if (parent[u] != v) {
                        int cycleLen = dist[u] + dist[v] + 1;
                        ans = Math.min(ans, cycleLen);
                    }
                }
            }

            // 3 is the minimum possible cycle length in a simple graph
            if (ans == 3) {
                return 3;
            }
        }

        return (ans == Integer.MAX_VALUE) ? -1 : ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna