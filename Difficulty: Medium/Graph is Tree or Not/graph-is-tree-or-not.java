class Solution {
    private int[] parent;
    private int[] rank;

    public boolean isTree(int V, int[][] edges) {
        // A tree with V vertices must have exactly V - 1 edges
        if (edges.length != V - 1) {
            return false;
        }

        parent = new int[V];
        rank = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // If u and v are already connected, adding this edge creates a cycle
            // (this also handles self-loops u == v and multiple edges)
            if (!union(u, v)) {
                return false;
            }
        }

        return true;
    }

    private int find(int i) {
        while (parent[i] != i) {
            parent[i] = parent[parent[i]]; // Path compression
            i = parent[i];
        }
        return i;
    }

    private boolean union(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);

        if (rootU == rootV) {
            return false;
        }

        // Union by rank
        if (rank[rootU] < rank[rootV]) {
            parent[rootU] = rootV;
        } else if (rank[rootU] > rank[rootV]) {
            parent[rootV] = rootU;
        } else {
            parent[rootV] = rootU;
            rank[rootU]++;
        }
        return true;
    }
}