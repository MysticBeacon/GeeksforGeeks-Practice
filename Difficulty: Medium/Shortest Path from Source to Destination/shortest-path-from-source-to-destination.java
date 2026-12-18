import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int V = adj.size(); // Vertices are 1-indexed: vertex u is at adj.get(u - 1)

        // Step 1: Run Dijkstra starting from dest to find shortest distance from every node to dest
        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[dest] = 0;

        // PriorityQueue stores {distance, node}
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];

            if (d > dist[u]) {
                continue;
            }

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        // If src cannot reach dest, return [-1]
        ArrayList<Integer> path = new ArrayList<>();
        if (dist[src] == Long.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        // Step 2: Reconstruct the lexicographically smallest shortest path from src to dest
        int curr = src;
        path.add(curr);

        while (curr != dest) {
            int nextNode = Integer.MAX_VALUE;

            for (ArrayList<Integer> edge : adj.get(curr - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                // Check if edge (curr -> v) lies on a shortest path to dest
                if (dist[v] != Long.MAX_VALUE && w + dist[v] == dist[curr]) {
                    if (v < nextNode) {
                        nextNode = v;
                    }
                }
            }

            curr = nextNode;
            path.add(curr);
        }

        return path;
    }
}