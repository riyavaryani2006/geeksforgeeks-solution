import java.util.*;

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{0, 0});

        int mstWeight = 0;
        int visitedCount = 0;

        while (!pq.isEmpty() && visitedCount < V) {
            int[] curr = pq.poll();
            int wt = curr[0];
            int u = curr[1];

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            mstWeight += wt;
            visitedCount++;

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int edgeWt = edge.get(1);
                if (!visited[v]) {
                    pq.offer(new int[]{edgeWt, v});
                }
            }
        }

        return mstWeight;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna