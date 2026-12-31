class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            bit[i] += 1;
            int next = i + (i & -i);
            if (next <= n) {
                bit[next] += bit[i];
            }
        }

        int[] res = new int[n];
        int pos = 0;

        for (int k = 1; k <= n; k++) {
            int rem = n - k + 1;
            pos = (pos + k) % rem;

            int target = pos + 1;
            int idx = 0;
            int step = Integer.highestOneBit(n);
            while (step > 0) {
                if (idx + step <= n && bit[idx + step] < target) {
                    target -= bit[idx + step];
                    idx += step;
                }
                step >>= 1;
            }
            idx++;

            res[idx - 1] = k;

            for (int i = idx; i <= n; i += i & -i) {
                bit[i]--;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        for (int x : res) {
            ans.add(x);
        }
        return ans;
    }
}