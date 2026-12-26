class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        int dir = -1;

        for (int i = 1; i < n; i++) {
            if (dir == -1) {
                if (pairs[i][1] > pairs[i - 1][1]) {
                    dir = 1;
                }
            } else {
                if (pairs[i][1] < pairs[i - 1][1]) {
                    deques++;
                    dir = -1;
                }
            }
        }

        return deques;
    }
}