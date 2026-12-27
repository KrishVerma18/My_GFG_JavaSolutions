class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long k = (long) r - l + 1;
        if (n < 3 || n > 2 * k - 1) {
            return new int[]{-1};
        }

        int[] res = new int[n];
        int peakIdx = (int) Math.max(1, n - k);

        for (int i = 0; i <= peakIdx; i++) {
            res[i] = r - (peakIdx - i);
        }

        for (int i = peakIdx + 1; i < n; i++) {
            res[i] = r - (i - peakIdx);
        }

        return res;
    }
}