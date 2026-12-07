import java.util.Arrays;

class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        if (src == dst) {
            return 0;
        }

        final int INF = (int) 1e9;
        int[] dist = new int[V];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int step = 0; step <= k; step++) {
            int[] nextDist = Arrays.copyOf(dist, V);

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (dist[u] != INF && dist[u] + w < nextDist[v]) {
                    nextDist[v] = dist[u] + w;
                }
            }

            dist = nextDist;
        }

        return dist[dst] == INF ? -1 : dist[dst];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna