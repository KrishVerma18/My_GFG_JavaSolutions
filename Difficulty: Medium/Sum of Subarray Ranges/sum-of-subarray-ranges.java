class Solution {
    public int subarrayRanges(int[] arr) {
        return (int) (sumMax(arr) - sumMin(arr));
    }

    private long sumMax(int[] arr) {
        int n = arr.length;
        long total = 0;
        java.util.ArrayDeque<Integer> stack = new java.util.ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] <= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                total += (long) arr[mid] * (mid - left) * (right - mid);
            }
            stack.push(i);
        }
        return total;
    }

    private long sumMin(int[] arr) {
        int n = arr.length;
        long total = 0;
        java.util.ArrayDeque<Integer> stack = new java.util.ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] >= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                total += (long) arr[mid] * (mid - left) * (right - mid);
            }
            stack.push(i);
        }
        return total;
    }
}