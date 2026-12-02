class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for (int start = 0; start < n; start++) {
            if (color[start] != -1) {
                continue;
            }

            Queue<Integer> queue = new ArrayDeque<>();
            color[start] = 0;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int u = queue.poll();
                int nextColor = 1 - color[u];

                for (int v : adj.get(u)) {
                    if (color[v] == -1) {
                        color[v] = nextColor;
                        queue.offer(v);
                    } else if (color[v] == color[u]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna