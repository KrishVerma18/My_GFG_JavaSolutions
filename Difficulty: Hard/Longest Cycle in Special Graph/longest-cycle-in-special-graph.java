class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        int maxCycle = -1;

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }

            Map<Integer, Integer> stepIndex = new HashMap<>();
            int curr = i;
            int step = 0;

            while (curr != -1 && !visited[curr]) {
                visited[curr] = true;
                stepIndex.put(curr, step++);
                curr = adj.get(curr).isEmpty() ? -1 : adj.get(curr).get(0);
            }

            if (curr != -1 && stepIndex.containsKey(curr)) {
                maxCycle = Math.max(maxCycle, step - stepIndex.get(curr));
            }
        }

        return maxCycle;
    }
}