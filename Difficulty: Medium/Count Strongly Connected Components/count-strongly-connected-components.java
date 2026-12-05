
import java.util.*;

class Solution {

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        ArrayList<Integer> order = new ArrayList<>();

        // Step 1: DFS and store finishing order
        for (int i = 0; i < V; i++) {

            if (!visited[i]) {

                Stack<Integer> stack = new Stack<>();
                Stack<Integer> index = new Stack<>();

                stack.push(i);
                index.push(0);
                visited[i] = true;

                while (!stack.isEmpty()) {

                    int node = stack.peek();
                    int idx = index.pop();

                    if (idx < adj.get(node).size()) {

                        index.push(idx + 1);

                        int neighbor = adj.get(node).get(idx);

                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            stack.push(neighbor);
                            index.push(0);
                        }

                    } else {

                        stack.pop();
                        order.add(node);
                    }
                }
            }
        }

        // Step 2: Reverse the graph
        ArrayList<ArrayList<Integer>> reverse =
            new ArrayList<>();

        for (int i = 0; i < V; i++) {
            reverse.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                reverse.get(neighbor).add(i);
            }
        }

        // Step 3: DFS on reversed graph
        Arrays.fill(visited, false);

        int count = 0;

        for (int i = order.size() - 1; i >= 0; i--) {

            int node = order.get(i);

            if (!visited[node]) {

                count++;

                Stack<Integer> stack = new Stack<>();

                stack.push(node);
                visited[node] = true;

                while (!stack.isEmpty()) {

                    int current = stack.pop();

                    for (int neighbor : reverse.get(current)) {

                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            stack.push(neighbor);
                        }
                    }
                }
            }
        }

        return count;
    }
}
