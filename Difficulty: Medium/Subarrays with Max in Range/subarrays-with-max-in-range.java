class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return countAtMost(arr, r) - countAtMost(arr, l - 1);
    }

    private int countAtMost(int[] arr, int maxVal) {
        int count = 0;
        int currentLength = 0;

        for (int num : arr) {
            if (num <= maxVal) {
                currentLength++;
                count += currentLength;
            } else {
                currentLength = 0;
            }
        }

        return count;
    }
}