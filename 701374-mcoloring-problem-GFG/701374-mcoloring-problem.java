class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int v = adj.size();
        int[] color = new int[v];
        return solve(0, v, m, adj, color);
    }

    private boolean solve(int node, int v, int m, ArrayList<ArrayList<Integer>> adj, int[] color) {
        if (node == v) {
            return true;
        }

        for (int c = 1; c <= m; c++) {
            if (isSafe(node, c, adj, color)) {
                color[node] = c;
                if (solve(node + 1, v, m, adj, color)) {
                    return true;
                }
                color[node] = 0; // backtrack
            }
        }

        return false;
    }

    private boolean isSafe(int node, int c, ArrayList<ArrayList<Integer>> adj, int[] color) {
        for (int neighbor : adj.get(node)) {
            if (color[neighbor] == c) {
                return false;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna