
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int[] indegree = new int[V];

        // Calculate indegree
        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                indegree[v]++;
            }
        }

        boolean[][] ancestors = new boolean[V][V];

        Queue<Integer> queue = new LinkedList<>();

        // Add vertices with indegree 0
        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Topological sorting
        while (!queue.isEmpty()) {

            int u = queue.poll();

            for (int v : adj.get(u)) {

                // Mark u as ancestor of v
                ancestors[v][u] = true;

                // Copy ancestors of u to v
                for (int i = 0; i < V; i++) {
                    if (ancestors[u][i]) {
                        ancestors[v][i] = true;
                    }
                }

                indegree[v]--;

                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        // Build final answer
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {

            ArrayList<Integer> list = new ArrayList<>();

            for (int j = 0; j < V; j++) {
                if (ancestors[i][j]) {
                    list.add(j);
                }
            }

            ans.add(list);
        }

        return ans;
    }
}
