import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int n = adj.size(); // vertices are 1..n, stored at 0..n-1 in adj
        final long INF = Long.MAX_VALUE / 4;

        long[] distToDest = new long[n + 1];
        Arrays.fill(distToDest, INF);

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        distToDest[dest] = 0L;
        pq.offer(new long[]{0L, dest});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long d = curr[0];
            int u = (int) curr[1];

            if (d > distToDest[u]) continue;
            if (u - 1 < 0 || u - 1 >= n) continue;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                long w = edge.get(1);
                if (v >= 1 && v <= n && d + w < distToDest[v]) {
                    distToDest[v] = d + w;
                    pq.offer(new long[]{distToDest[v], v});
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();
        if (distToDest[src] >= INF) {
            path.add(-1);
            return path;
        }

        int curr = src;
        long rem = distToDest[src];
        path.add(curr);

        while (curr != dest) {
            int bestNext = -1;
            long bestWeight = 0L;

            ArrayList<ArrayList<Integer>> neighbors = adj.get(curr - 1);
            for (ArrayList<Integer> edge : neighbors) {
                int v = edge.get(0);
                long w = edge.get(1);
                if (v >= 1 && v <= n && distToDest[v] < INF && w + distToDest[v] == rem) {
                    if (bestNext == -1 || v < bestNext) {
                        bestNext = v;
                        bestWeight = w;
                    }
                }
            }

            if (bestNext == -1) {
                ArrayList<Integer> unreachable = new ArrayList<>();
                unreachable.add(-1);
                return unreachable;
            }

            curr = bestNext;
            rem -= bestWeight;
            path.add(curr);
        }

        return path;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna