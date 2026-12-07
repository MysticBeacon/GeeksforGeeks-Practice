
import java.util.*;

class Solution {
    public int findCheapestCost(int n, int[][] edges, int src, int dst, int k) {

        int INF = Integer.MAX_VALUE;
        int[] dist = new int[n];

        Arrays.fill(dist, INF);
        dist[src] = 0;

        // At most k intermediate nodes = k + 1 edges
        for (int i = 0; i <= k; i++) {

            int[] temp = dist.clone();

            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (dist[u] != INF) {
                    temp[v] = Math.min(temp[v], dist[u] + w);
                }
            }

            dist = temp;
        }

        return dist[dst] == INF ? -1 : dist[dst];
    }
}
