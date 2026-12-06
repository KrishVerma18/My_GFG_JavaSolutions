class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            rev.add(new ArrayList<>());
        }
        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                rev.get(v).add(u);
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[n];
            dfs(i, rev, visited);
            ArrayList<Integer> ancestors = new ArrayList<>();
            for (int u = 0; u < n; u++) {
                if (u != i && visited[u]) {
                    ancestors.add(u);
                }
            }
            ans.add(ancestors);
        }
        return ans;
    }

    private void dfs(int curr, ArrayList<ArrayList<Integer>> rev, boolean[] visited) {
        visited[curr] = true;
        for (int prev : rev.get(curr)) {
            if (!visited[prev]) {
                dfs(prev, rev, visited);
            }
        }
    }
}