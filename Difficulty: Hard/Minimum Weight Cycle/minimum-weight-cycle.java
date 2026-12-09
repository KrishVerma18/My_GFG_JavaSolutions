class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < V; i++) {
            for (ArrayList<Integer> edge : adj.get(i)) {
                int j = edge.get(0);
                int w = edge.get(1);

                if (i < j) {
                    int dist = shortestPath(V, adj, i, j, w);
                    if (dist != Integer.MAX_VALUE) {
                        ans = Math.min(ans, dist + w);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    private int shortestPath(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest, int edgeWeight) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});

        boolean skippedDirectEdge = false;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > dist[u]) {
                continue;
            }

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (!skippedDirectEdge && ((u == src && v == dest && w == edgeWeight) || (u == dest && v == src && w == edgeWeight))) {
                    skippedDirectEdge = true;
                    continue;
                }

                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        return dist[dest];
    }
}