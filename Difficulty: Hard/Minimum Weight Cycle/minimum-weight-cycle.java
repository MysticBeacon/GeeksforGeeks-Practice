
import java.util.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int n = adj.size();
        long INF = (long) 1e18;

        long[][] dist = new long[n][n];
        long[][] weight = new long[n][n];

        // Initialize matrices
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            Arrays.fill(weight[i], INF);

            dist[i][i] = 0;
            weight[i][i] = 0;
        }

        // Build adjacency and distance matrices
        for (int u = 0; u < n; u++) {

            for (ArrayList<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int w = edge.get(1);

                weight[u][v] = Math.min(weight[u][v], w);
                dist[u][v] = Math.min(dist[u][v], w);
            }
        }

        long ans = INF;

        // Modified Floyd-Warshall
        for (int k = 0; k < n; k++) {

            // Check minimum cycle before updating distances
            for (int i = 0; i < k; i++) {

                for (int j = i + 1; j < k; j++) {

                    if (dist[i][j] != INF &&
                        weight[i][k] != INF &&
                        weight[k][j] != INF) {

                        long cycle = dist[i][j]
                                   + weight[i][k]
                                   + weight[k][j];

                        ans = Math.min(ans, cycle);
                    }
                }
            }

            // Floyd-Warshall distance update
            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (dist[i][k] != INF &&
                        dist[k][j] != INF) {

                        dist[i][j] = Math.min(
                            dist[i][j],
                            dist[i][k] + dist[k][j]
                        );
                    }
                }
            }
        }

        return (int) ans;
    }
}
