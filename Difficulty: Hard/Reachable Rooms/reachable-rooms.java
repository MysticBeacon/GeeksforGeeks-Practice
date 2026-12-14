
import java.util.*;

class Solution {

    public int reachableRooms(int n, int[][] gates) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            rev.get(v).add(u);
        }

        boolean[] visited = new boolean[n + 1];
        ArrayList<Integer> order = new ArrayList<>();

        int[] nodeStack = new int[n + 1];
        int[] indexStack = new int[n + 1];

        // First DFS
        for (int i = 1; i <= n; i++) {

            if (visited[i]) continue;

            int top = 0;
            nodeStack[top] = i;
            indexStack[top] = 0;
            visited[i] = true;

            while (top >= 0) {

                int u = nodeStack[top];

                if (indexStack[top] < adj.get(u).size()) {

                    int v = adj.get(u).get(indexStack[top]);
                    indexStack[top]++;

                    if (!visited[v]) {
                        visited[v] = true;
                        top++;
                        nodeStack[top] = v;
                        indexStack[top] = 0;
                    }

                } else {
                    order.add(u);
                    top--;
                }
            }
        }

        // Second DFS
        Arrays.fill(visited, false);

        int[] component = new int[n + 1];
        int[] componentSize = new int[n + 1];

        int sccCount = 0;
        int[] stack = new int[n + 1];

        for (int i = order.size() - 1; i >= 0; i--) {

            int u = order.get(i);

            if (visited[u]) continue;

            sccCount++;
            int size = 0;
            int top = 0;

            stack[top++] = u;
            visited[u] = true;
            component[u] = sccCount;

            while (top > 0) {

                int curr = stack[--top];
                size++;

                for (int v : rev.get(curr)) {

                    if (!visited[v]) {
                        visited[v] = true;
                        component[v] = sccCount;
                        stack[top++] = v;
                    }
                }
            }

            componentSize[sccCount] = size;
        }

        // Find sink SCCs
        boolean[] hasOutgoing = new boolean[sccCount + 1];

        for (int[] edge : gates) {

            int u = edge[0];
            int v = edge[1];

            if (component[u] != component[v]) {
                hasOutgoing[component[u]] = true;
            }
        }

        int sinkCount = 0;
        int answer = 0;

        for (int i = 1; i <= sccCount; i++) {

            if (!hasOutgoing[i]) {
                sinkCount++;
                answer = componentSize[i];
            }
        }

        return sinkCount == 1 ? answer : 0;
    }
}
