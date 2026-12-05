class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                dfsOrder(i, adj, visited, stack);
            }
        }

        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>(v);
        for (int i = 0; i < v; i++) {
            revAdj.add(new ArrayList<>());
        }
        for (int u = 0; u < v; u++) {
            for (int neighbor : adj.get(u)) {
                revAdj.get(neighbor).add(u);
            }
        }

        Arrays.fill(visited, false);
        int sccCount = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                sccCount++;
                dfsReverse(node, revAdj, visited);
            }
        }

        return sccCount;
    }

    private void dfsOrder(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[u] = true;
        for (int neighbor : adj.get(u)) {
            if (!visited[neighbor]) {
                dfsOrder(neighbor, adj, visited, stack);
            }
        }
        stack.push(u);
    }

    private void dfsReverse(int u, ArrayList<ArrayList<Integer>> revAdj, boolean[] visited) {
        visited[u] = true;
        for (int neighbor : revAdj.get(u)) {
            if (!visited[neighbor]) {
                dfsReverse(neighbor, revAdj, visited);
            }
        }
    }
}