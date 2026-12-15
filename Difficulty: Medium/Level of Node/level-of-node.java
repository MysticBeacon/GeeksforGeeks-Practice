import java.util.*;

class Solution {
    // Updated signature: only 2 parameters (adj and x)
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();

        if (x == 0) {
            return 0;
        }
        if (x >= V) {
            return -1;
        }

        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(0);
        visited[0] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                if (curr == x) {
                    return level;
                }

                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.add(neighbor);
                    }
                }
            }
            level++;
        }

        return -1;
    }
}