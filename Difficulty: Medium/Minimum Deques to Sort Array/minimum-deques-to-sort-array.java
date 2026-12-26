import java.util.*;

public class Solution {
    public static int minDeques(int[] arr) {
        int n = arr.length;
        if (n <= 1) return n;

        // Pair each value with its original index
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        // Sort by value in ascending order
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[0]));

        int deques = 1;
        // false = currently in the decreasing phase of the V-shape
        // true  = currently in the increasing phase of the V-shape
        boolean increasing = false;

        for (int i = 1; i < n; i++) {
            int prevIdx = pairs[i - 1][1];
            int currIdx = pairs[i][1];

            if (!increasing) {
                // If index starts rising, switch to the increasing phase
                if (currIdx > prevIdx) {
                    increasing = true;
                }
            } else {
                // If index drops during the increasing phase, the V-shape ends;
                // start a new deque in the decreasing phase
                if (currIdx < prevIdx) {
                    deques++;
                    increasing = false;
                }
            }
        }

        return deques;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 6, 0, 9, 5, 4};
        System.out.println(minDeques(arr1)); // Output: 2

        int[] arr2 = {50, 45, 55, 60, 65, 40, 70, 35, 30, 75};
        System.out.println(minDeques(arr2)); // Output: 1
    }
}