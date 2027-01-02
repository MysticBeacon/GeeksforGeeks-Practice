class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return (int) (countAtMost(arr, r) - countAtMost(arr, l - 1));
    }

    private long countAtMost(int[] arr, int bound) {
        long total = 0;
        long streak = 0;

        for (int num : arr) {
            if (num <= bound) {
                streak++;
                total += streak;
            } else {
                streak = 0;
            }
        }

        return total;
    }
}