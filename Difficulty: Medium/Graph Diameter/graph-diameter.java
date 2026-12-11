
import java.util.*;

class Solution {

    // BFS to find the farthest vertex and its distance
    private int[] bfs(ArrayList<ArrayList<Integer>> adj, int start) {

        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] dist = new int[n];

        Queue<Integer> q = new LinkedList<>();

        q.add(start);
        visited[start] = true;

        int farthestNode = start;
        int maxDist = 0;

        while (!q.isEmpty()) {

            int node = q.poll();

            for (int neighbor : adj.get(node)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    dist[neighbor] = dist[node] + 1;

                    q.add(neighbor);

                    if (dist[neighbor] > maxDist) {
                        maxDist = dist[neighbor];
                        farthestNode = neighbor;
                    }
                }
            }
        }

        return new int[]{farthestNode, maxDist};
    }

    public int diameter(ArrayList<ArrayList<Integer>> adj) {

        // First BFS: Find one endpoint of the diameter
        int[] first = bfs(adj, 0);

        int farthestNode = first[0];

        // Second BFS: Find the diameter
        int[] second = bfs(adj, farthestNode);

        return second[1];
    }
}
