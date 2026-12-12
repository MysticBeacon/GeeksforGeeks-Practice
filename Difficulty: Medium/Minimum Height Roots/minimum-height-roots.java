
import java.util.*;

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        ArrayList<Integer> ans = new ArrayList<>();

        if (n == 1) {
            ans.add(0);
            return ans;
        }

        int[] degree = new int[n];

        Queue<Integer> q = new LinkedList<>();

        // Calculate degrees and identify leaf nodes
        for (int i = 0; i < n; i++) {
            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                q.add(i);
            }
        }

        // Remove leaf nodes level by level
        while (n > 2) {

            int size = q.size();

            n -= size;

            for (int i = 0; i < size; i++) {

                int leaf = q.poll();

                for (int neighbour : adj.get(leaf)) {

                    degree[neighbour]--;

                    if (degree[neighbour] == 1) {
                        q.add(neighbour);
                    }
                }
            }
        }

        // Remaining nodes are minimum height roots
        while (!q.isEmpty()) {
            ans.add(q.poll());
        }

        return ans;
    }
}
