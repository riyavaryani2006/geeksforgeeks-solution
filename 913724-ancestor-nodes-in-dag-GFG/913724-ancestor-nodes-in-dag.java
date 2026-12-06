class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            revAdj.add(new ArrayList<>());
        }

        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                revAdj.get(v).add(u);
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            boolean[] visited = new boolean[V];
            ArrayList<Integer> ancestors = new ArrayList<>();

            dfs(i, revAdj, visited, ancestors);
            Collections.sort(ancestors);
            ans.add(ancestors);
        }

        return ans;
    }

    private void dfs(int curr, ArrayList<ArrayList<Integer>> revAdj,
                     boolean[] visited, ArrayList<Integer> ancestors) {
        visited[curr] = true;

        for (int parent : revAdj.get(curr)) {
            if (!visited[parent]) {
                ancestors.add(parent);
                dfs(parent, revAdj, visited, ancestors);
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna