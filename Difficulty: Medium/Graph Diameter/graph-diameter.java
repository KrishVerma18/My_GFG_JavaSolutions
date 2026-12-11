class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] firstBfs = bfs(0, n, adj);
        int[] secondBfs = bfs(firstBfs[0], n, adj);
        return secondBfs[1];
    }

    private int[] bfs(int start, int n, ArrayList<ArrayList<Integer>> adj) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> queue = new LinkedList<>();

        dist[start] = 0;
        queue.add(start);

        int farthestNode = start;
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int next : adj.get(curr)) {
                if (dist[next] == -1) {
                    dist[next] = dist[curr] + 1;
                    queue.add(next);
                    if (dist[next] > maxDist) {
                        maxDist = dist[next];
                        farthestNode = next;
                    }
                }
            }
        }

        return new int[]{farthestNode, maxDist};
    }
}