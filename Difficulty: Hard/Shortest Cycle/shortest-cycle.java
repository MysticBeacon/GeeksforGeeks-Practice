
import java.util.*;

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int src = 0; src < V; src++) {

            int[] dist = new int[V];
            int[] parent = new int[V];

            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> q = new LinkedList<>();

            q.add(src);
            dist[src] = 0;

            while (!q.isEmpty()) {

                int u = q.poll();

                for (int v : adj.get(u)) {

                    if (dist[v] == -1) {

                        dist[v] = dist[u] + 1;
                        parent[v] = u;

                        q.add(v);
                    }

                    else if (parent[u] != v) {

                        int cycleLength =
                            dist[u] + dist[v] + 1;

                        ans = Math.min(ans, cycleLength);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
