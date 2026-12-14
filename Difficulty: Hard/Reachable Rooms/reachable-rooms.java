class Solution {
    private int timer = 0;

    int reachableRooms(int n, int gates[][]) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] g : gates) {
            adj.get(g[0]).add(g[1]);
        }

        int[] disc = new int[n + 1];
        int[] low = new int[n + 1];
        boolean[] onStack = new boolean[n + 1];
        int[] sccId = new int[n + 1];
        Deque<Integer> stack = new ArrayDeque<>();
        int sccCount = 0;

        for (int i = 1; i <= n; i++) {
            if (disc[i] == 0) {
                sccCount = dfs(i, adj, disc, low, onStack, stack, sccId, sccCount);
            }
        }

        if (sccCount == 1) {
            return n;
        }

        int[] outDegree = new int[sccCount];
        for (int u = 1; u <= n; u++) {
            for (int v : adj.get(u)) {
                if (sccId[u] != sccId[v]) {
                    outDegree[sccId[u]]++;
                }
            }
        }

        int sinkCount = 0;
        int sinkId = -1;
        for (int c = 0; c < sccCount; c++) {
            if (outDegree[c] == 0) {
                sinkCount++;
                sinkId = c;
            }
        }

        if (sinkCount != 1) {
            return 0;
        }

        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (sccId[i] == sinkId) {
                ans++;
            }
        }
        return ans;
    }

    private int dfs(
        int u,
        List<List<Integer>> adj,
        int[] disc,
        int[] low,
        boolean[] onStack,
        Deque<Integer> stack,
        int[] sccId,
        int sccCount
    ) {
        disc[u] = low[u] = ++timer;
        stack.push(u);
        onStack[u] = true;

        for (int v : adj.get(u)) {
            if (disc[v] == 0) {
                sccCount = dfs(v, adj, disc, low, onStack, stack, sccId, sccCount);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            while (true) {
                int node = stack.pop();
                onStack[node] = false;
                sccId[node] = sccCount;
                if (node == u) {
                    break;
                }
            }
            sccCount++;
        }
        return sccCount;
    }
}