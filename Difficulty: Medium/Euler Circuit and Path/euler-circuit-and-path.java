import java.util.*;

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        // Step 1: Find a vertex with non-zero degree to start traversal
        int startNode = -1;
        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty()) {
                startNode = i;
                break;
            }
        }

        // Edge case: If there are no edges in the graph, an Eulerian Circuit exists
        if (startNode == -1) {
            return 2;
        }

        // Step 2: Check if all non-zero degree vertices are connected using BFS/DFS
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(startNode);
        visited[startNode] = true;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int neighbor : adj.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        // If any vertex with degree > 0 was not visited, the graph is disconnected
        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return 0;
            }
        }

        // Step 3: Count vertices with odd degrees
        int oddDegreeCount = 0;
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0) {
                oddDegreeCount++;
            }
        }

        if (oddDegreeCount == 0) {
            return 2; // Eulerian Circuit
        } else if (oddDegreeCount == 2) {
            return 1; // Eulerian Path
        } else {
            return 0; // Neither
        }
    }
}