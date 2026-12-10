class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int start = 0; start < n; start++) {
            int[] dist = new int[n];
            int[] parent = new int[n];
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> q = new LinkedList<>();
            dist[start] = 0;
            q.add(start);

            while (!q.isEmpty()) {
                int curr = q.poll();
                for (int nxt : adj.get(curr)) {
                    if (dist[nxt] == -1) {
                        dist[nxt] = dist[curr] + 1;
                        parent[nxt] = curr;
                        q.add(nxt);
                    } else if (parent[curr] != nxt) {
                        ans = Math.min(ans, dist[curr] + dist[nxt] + 1);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}