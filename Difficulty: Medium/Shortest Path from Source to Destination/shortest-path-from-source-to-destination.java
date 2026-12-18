class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int V = adj.size();
        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[dest] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long d = curr[0];
            int u = (int) curr[1];

            if (d > dist[u]) continue;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new long[]{dist[v], v});
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();
        if (dist[src] == Long.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        int curr = src;
        path.add(curr);

        while (curr != dest) {
            int nextNode = Integer.MAX_VALUE;

            for (ArrayList<Integer> edge : adj.get(curr - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[v] != Long.MAX_VALUE && w + dist[v] == dist[curr]) {
                    if (v < nextNode) {
                        nextNode = v;
                    }
                }
            }

            curr = nextNode;
            path.add(curr);
        }

        return path;
    }
}