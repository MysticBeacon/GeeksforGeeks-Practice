import java.util.*;

class Solution {
    static int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        boolean[] visited = new boolean[V];

        pq.offer(new int[]{0, 0});

        int totalWeight = 0;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int weight = curr[0];
            int node = curr[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            totalWeight += weight;

            for (ArrayList<Integer> edge : adj.get(node)) {

                int adjNode = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[adjNode]) {
                    pq.offer(new int[]{edgeWeight, adjNode});
                }
            }
        }

        return totalWeight;
    }
}