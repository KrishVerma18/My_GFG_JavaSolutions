class Solution {
    public int longestEqualK(int[] arr, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int left = 0, maxLen = 0;
        long sum = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right]) {
                dq.pollLast();
            }
            dq.addLast(right);

            while ((long) arr[dq.peekFirst()] * (right - left + 1) - sum > k) {
                sum -= arr[left];
                if (dq.peekFirst() == left) {
                    dq.pollFirst();
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}