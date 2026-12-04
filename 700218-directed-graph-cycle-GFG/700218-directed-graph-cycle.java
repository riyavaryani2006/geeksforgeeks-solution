import java.util.ArrayList;

class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        boolean[] inRecursionStack = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfs(i, adj, visited, inRecursionStack)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int u, ArrayList<ArrayList<Integer>> adj,
                        boolean[] visited, boolean[] inRecursionStack) {
        visited[u] = true;
        inRecursionStack[u] = true;

        for (int v : adj.get(u)) {
            if (!visited[v]) {
                if (dfs(v, adj, visited, inRecursionStack)) {
                    return true;
                }
            } else if (inRecursionStack[v]) {
                return true;
            }
        }

        inRecursionStack[u] = false;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna