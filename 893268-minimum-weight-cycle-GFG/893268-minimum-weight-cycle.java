import java.util.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        int INF = (int) 1e9;
        int ans = INF;

        for (int u = 0; u < V; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                // Avoid evaluating the same undirected edge twice
                if (u > v) continue;

                int shortestPath = dijkstraSkipEdge(V, adj, u, v, w, INF);
                if (shortestPath < INF) {
                    ans = Math.min(ans, w + shortestPath);
                }
            }
        }

        return ans == INF ? -1 : ans;
    }

    private int dijkstraSkipEdge(
            int V,
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int src,
            int target,
            int skipWeight,
            int INF
    ) {
        int[] dist = new int[V];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        // Min-heap storing {distance, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src});

        boolean skippedOnce = false;

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0];
            int curr = top[1];

            if (d > dist[curr]) continue;
            if (curr == target) return dist[target];

            for (ArrayList<Integer> neighbor : adj.get(curr)) {
                int nxt = neighbor.get(0);
                int wt = neighbor.get(1);

                // Skip only the single edge under evaluation so parallel/other edges still work
                boolean isTargetEdge =
                        (!skippedOnce) &&
                        ((curr == src && nxt == target && wt == skipWeight) ||
                         (curr == target && nxt == src && wt == skipWeight));

                if (isTargetEdge) {
                    skippedOnce = true;
                    continue;
                }

                if (d + wt < dist[nxt]) {
                    dist[nxt] = d + wt;
                    pq.offer(new int[]{dist[nxt], nxt});
                }
            }
        }

        return dist[target];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna