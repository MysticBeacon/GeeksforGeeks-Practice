import java.util.Arrays;

class Solution {
    public int getMinDiff(int[] arr, int k) {
        int n = arr.length;
        if (n <= 1) {
            return 0;
        }

        Arrays.sort(arr);

        // Initial difference if all towers are shifted in the same direction
        int ans = arr[n - 1] - arr[0];

        int smallest = arr[0] + k;
        int largest = arr[n - 1] - k;

        for (int i = 0; i < n - 1; i++) {
            // Skip if decreasing arr[i + 1] by k would make it negative
            if (arr[i + 1] - k < 0) {
                continue;
            }

            int minHeight = Math.min(smallest, arr[i + 1] - k);
            int maxHeight = Math.max(largest, arr[i] + k);

            ans = Math.min(ans, maxHeight - minHeight);
        }

        return ans;
    }
}