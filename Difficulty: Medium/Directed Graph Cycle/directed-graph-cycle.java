class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] state = new int[n];

        for (int i = 0; i < n; i++) {
            if (state[i] == 0 && dfs(i, adj, state)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfs(int node, ArrayList<ArrayList<Integer>> adj, int[] state) {
        state[node] = 1;

        for (int neighbor : adj.get(node)) {
            if (state[neighbor] == 1) {
                return true;
            }
            if (state[neighbor] == 0 && dfs(neighbor, adj, state)) {
                return true;
            }
        }

        state[node] = 2;
        return false;
    }
}