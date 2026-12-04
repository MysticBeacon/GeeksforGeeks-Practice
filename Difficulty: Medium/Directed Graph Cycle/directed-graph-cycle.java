
class Solution {

    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int[] visited = new int[V];

        for (int i = 0; i < V; i++) {

            if (visited[i] == 0) {

                if (dfs(i, adj, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(int node,
                        ArrayList<ArrayList<Integer>> adj,
                        int[] visited) {

        // Mark as currently visiting
        visited[node] = 1;

        for (int neighbor : adj.get(node)) {

            // Cycle detected
            if (visited[neighbor] == 1) {
                return true;
            }

            // Visit unvisited neighbor
            if (visited[neighbor] == 0) {

                if (dfs(neighbor, adj, visited)) {
                    return true;
                }
            }
        }

        // Mark as completely visited
        visited[node] = 2;

        return false;
    }
}
