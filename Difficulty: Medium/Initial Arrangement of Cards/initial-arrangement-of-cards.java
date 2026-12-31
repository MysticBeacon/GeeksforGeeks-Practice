class Solution {
    ArrayList<Integer> rotation(int n) {
        int[] ans = new int[n];
        int[] bit = new int[n + 1];

        // Initialize Fenwick Tree in O(n) with all slots marked as empty (1)
        for (int i = 1; i <= n; i++) {
            bit[i] += 1;
            int parent = i + (i & -i);
            if (parent <= n) {
                bit[parent] += bit[i];
            }
        }

        int maxPow = Integer.highestOneBit(n);
        int rem = n;
        int pos = 0;

        for (int k = 1; k <= n; k++) {
            pos = (pos + k) % rem;

            // Find the (pos + 1)-th empty slot (1-based) using binary lifting
            int target = pos + 1;
            int idx = 0;
            for (int step = maxPow; step > 0; step >>= 1) {
                if (idx + step <= n && bit[idx + step] < target) {
                    idx += step;
                    target -= bit[idx];
                }
            }
            idx++;

            ans[idx - 1] = k;
            for (int i = idx; i <= n; i += i & -i) {
                bit[i] -= 1;
            }

            rem--;
        }

        ArrayList<Integer> result = new ArrayList<>(n);
        for (int val : ans) {
            result.add(val);
        }
        return result;
    }
}