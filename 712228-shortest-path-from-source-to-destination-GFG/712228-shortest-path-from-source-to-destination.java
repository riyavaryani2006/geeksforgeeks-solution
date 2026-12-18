import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int n = adj.size();
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        @SuppressWarnings("unchecked")
        ArrayList<Integer>[] bestPath = new ArrayList[n + 1];

        PriorityQueue<State> pq = new PriorityQueue<>((a, b) -> {
            if (a.dist != b.dist) return Long.compare(a.dist, b.dist);
            return compareLists(a.path, b.path);
        });

        ArrayList<Integer> startPath = new ArrayList<>();
        startPath.add(src);
        dist[src] = 0L;
        bestPath[src] = startPath;
        pq.offer(new State(0L, src, startPath));

        while (!pq.isEmpty()) {
            State curr = pq.poll();
            int u = curr.node;

            if (curr.dist > dist[u]) continue;
            if (curr.dist == dist[u] && bestPath[u] != null && compareLists(curr.path, bestPath[u]) > 0) {
                continue;
            }

            ArrayList<ArrayList<Integer>> neighbors = (u - 1 >= 0 && u - 1 < n) ? adj.get(u - 1) : null;
            if (neighbors == null) continue;

            for (ArrayList<Integer> edge : neighbors) {
                int v = edge.get(0);
                long w = edge.get(1);
                if (v > n || dist[u] == Long.MAX_VALUE) continue;

                long newDist = dist[u] + w;
                ArrayList<Integer> nextPath = new ArrayList<>(curr.path);
                nextPath.add(v);

                boolean better = false;
                if (newDist < dist[v]) {
                    better = true;
                } else if (newDist == dist[v] && (bestPath[v] == null || compareLists(nextPath, bestPath[v]) < 0)) {
                    better = true;
                }

                if (better) {
                    dist[v] = newDist;
                    bestPath[v] = nextPath;
                    pq.offer(new State(newDist, v, nextPath));
                }
            }
        }

        if (dist[dest] == Long.MAX_VALUE || bestPath[dest] == null) {
            ArrayList<Integer> res = new ArrayList<>();
            res.add(-1);
            return res;
        }
        return bestPath[dest];
    }

    private int compareLists(List<Integer> a, List<Integer> b) {
        int len = Math.min(a.size(), b.size());
        for (int i = 0; i < len; i++) {
            int cmp = Integer.compare(a.get(i), b.get(i));
            if (cmp != 0) return cmp;
        }
        return Integer.compare(a.size(), b.size());
    }

    private static class State {
        long dist;
        int node;
        ArrayList<Integer> path;

        State(long dist, int node, ArrayList<Integer> path) {
            this.dist = dist;
            this.node = node;
            this.path = path;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna