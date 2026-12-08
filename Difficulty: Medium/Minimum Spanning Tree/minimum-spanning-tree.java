class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, 0});
        int totalWeight = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int weight = curr[0];
            int node = curr[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            totalWeight += weight;

            for (ArrayList<Integer> edge : adj.get(node)) {
                int nextNode = edge.get(0);
                int edgeWeight = edge.get(1);
                if (!visited[nextNode]) {
                    pq.offer(new int[]{edgeWeight, nextNode});
                }
            }
        }

        return totalWeight;
    }
}