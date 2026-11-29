
import java.util.*;

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int n = adj.size();

        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();

        q.add(u);
        dist[u] = 0;

        while (!q.isEmpty()) {

            int node = q.poll();

            if (node == v) {
                return dist[node];
            }

            for (int neighbor : adj.get(node)) {

                if (dist[neighbor] == -1) {

                    dist[neighbor] = dist[node] + 1;
                    q.add(neighbor);
                }
            }
        }

        return -1;
    }
}
