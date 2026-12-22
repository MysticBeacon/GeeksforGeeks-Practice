class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] result = new int[n];

        // 1. Build the difference array
        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            result[l] += count;
            if (r + 1 < n) {
                result[r + 1] -= count;
            }
        }

        // 2. Compute the prefix sum to get the final counts
        for (int i = 1; i < n; i++) {
            result[i] += result[i - 1];
        }

        return result;
    }
}