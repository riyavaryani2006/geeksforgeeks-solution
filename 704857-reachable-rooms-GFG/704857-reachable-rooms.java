import java.util.*;

class Solution {
    public int reachableRooms(int n, int[][] gates) {
        List<List<Integer>> adj = new ArrayList<>(n + 1);
        List<List<Integer>> revAdj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }

        for (int[] gate : gates) {
            int u = gate[0];
            int v = gate[1];
            adj.get(u).add(v);
            revAdj.get(v).add(u);
        }

        boolean[] visited = new boolean[n + 1];
        Deque<Integer> order = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, order);
            }
        }

        int[] sccId = new int[n + 1];
        Arrays.fill(sccId, -1);
        int sccCount = 0;
        List<Integer> sccSizes = new ArrayList<>();

        while (!order.isEmpty()) {
            int node = order.pop();
            if (sccId[node] == -1) {
                int size = dfs2(node, sccCount, revAdj, sccId);
                sccSizes.add(size);
                sccCount++;
            }
        }

        int[] outDegree = new int[sccCount];
        for (int[] gate : gates) {
            int su = sccId[gate[0]];
            int sv = sccId[gate[1]];
            if (su != sv) {
                outDegree[su]++;
            }
        }

        int sinkScc = -1;
        int sinkCount = 0;
        for (int c = 0; c < sccCount; c++) {
            if (outDegree[c] == 0) {
                sinkScc = c;
                sinkCount++;
            }
        }

        return sinkCount == 1 ? sccSizes.get(sinkScc) : 0;
    }

    private void dfs1(int u, List<List<Integer>> adj, boolean[] visited, Deque<Integer> order) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs1(v, adj, visited, order);
            }
        }
        order.push(u);
    }

    private int dfs2(int u, int id, List<List<Integer>> revAdj, int[] sccId) {
        sccId[u] = id;
        int count = 1;
        for (int v : revAdj.get(u)) {
            if (sccId[v] == -1) {
                count += dfs2(v, id, revAdj, sccId);
            }
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna