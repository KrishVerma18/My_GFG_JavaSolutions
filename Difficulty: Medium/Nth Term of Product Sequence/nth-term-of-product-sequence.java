class Solution {
    static final long MOD = 1000000007;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] dp = new long[n + 1];
        long prod = 1;

        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
            prod = (prod * dp[i]) % MOD;
        }

        for (int i = k; i <= n; i++) {
            dp[i] = prod;
            prod = (prod * dp[i]) % MOD;
            prod = (prod * modInverse(dp[i - k])) % MOD;
        }

        return (int) dp[n];
    }

    private long modInverse(long base) {
        long res = 1;
        long exp = MOD - 2;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }
}