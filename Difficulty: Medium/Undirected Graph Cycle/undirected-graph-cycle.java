
import java.util.*;

class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        boolean[] visited = new boolean[V];
        int[] parent = new int[V];

        Arrays.fill(parent, -1);

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {

                Queue<Integer> q = new LinkedList<>();
                q.add(i);
                visited[i] = true;

                while (!q.isEmpty()) {

                    int node = q.poll();

                    for (int neighbor : adj.get(node)) {

                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            parent[neighbor] = node;
                            q.add(neighbor);
                        }
                        else if (neighbor != parent[node]) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}
