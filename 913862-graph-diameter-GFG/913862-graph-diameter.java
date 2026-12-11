class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        if (n < 2) {
            return 0;
        }

        int[] firstPass = bfsFarthest(0, adj);
        int endpointA = firstPass[0];
        
        int[] secondPass = bfsFarthest(endpointA, adj);
        return secondPass[1];
    }

    private int[] bfsFarthest(int start, ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        dist[start] = 0;
        queue.offer(start);

        int farthestNode = start;
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            int currDist = dist[curr];

            if (currDist > maxDist) {
                maxDist = currDist;
                farthestNode = curr;
            }

            for (int next : adj.get(curr)) {
                if (dist[next] == -1) {
                    dist[next] = currDist + 1;
                    queue.offer(next);
                }
            }
        }

        return new int[]{farthestNode, maxDist};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna