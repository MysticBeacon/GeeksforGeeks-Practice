
import java.util.*;

class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        int[] color = new int[n];
        Arrays.fill(color, -1);

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            if (color[i] == -1) {
                color[i] = 0;
                q.offer(i);

                while (!q.isEmpty()) {
                    int node = q.poll();

                    for (int neighbor : adj.get(node)) {

                        if (color[neighbor] == -1) {
                            color[neighbor] = 1 - color[node];
                            q.offer(neighbor);
                        }

                        else if (color[neighbor] == color[node]) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}
