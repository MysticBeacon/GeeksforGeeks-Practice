
import java.util.*;

class Solution {
    int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int MOD = 1000000007;

        int[] indegree = new int[n];
        long[] dp = new long[n];

        // Calculate indegree of every vertex
        for (int i = 0; i < n; i++) {
            for (int neighbor : adj.get(i)) {
                indegree[neighbor]++;
            }
        }

        // Initialize BFS queue
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // One path exists from u to itself
        dp[u] = 1;

        // Topological sorting + DP
        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adj.get(node)) {

                // Count paths reaching neighbor
                dp[neighbor] = (dp[neighbor] + dp[node]) % MOD;

                // Update indegree
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return (int) dp[v];
    }
}
