
import java.util.*;

class Solution {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int v = adj.size();
        int[] color = new int[v];

        return solve(0, adj, m, color, v);
    }

    private boolean solve(int node, ArrayList<ArrayList<Integer>> adj,
                          int m, int[] color, int v) {

        // All vertices are colored
        if (node == v) {
            return true;
        }

        // Try all available colors
        for (int c = 1; c <= m; c++) {

            if (isSafe(node, c, adj, color)) {

                color[node] = c;

                if (solve(node + 1, adj, m, color, v)) {
                    return true;
                }

                // Backtracking
                color[node] = 0;
            }
        }

        return false;
    }

    private boolean isSafe(int node, int c,
                           ArrayList<ArrayList<Integer>> adj,
                           int[] color) {

        for (int neighbor : adj.get(node)) {
            if (color[neighbor] == c) {
                return false;
            }
        }

        return true;
    }
}
