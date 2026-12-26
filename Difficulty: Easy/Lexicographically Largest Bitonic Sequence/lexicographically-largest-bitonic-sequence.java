class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long maxLen = 2L * (r - l) + 1;
        if (n > maxLen) {
            return new int[]{-1};
        }

        int[] result = new int[n];
        int peakIdx = (int) Math.max(1L, (long) n - 1 - (r - l));

        int val = r - peakIdx;
        for (int i = 0; i <= peakIdx; i++) {
            result[i] = val++;
        }

        val = r - 1;
        for (int i = peakIdx + 1; i < n; i++) {
            result[i] = val--;
        }

        return result;
    }
}