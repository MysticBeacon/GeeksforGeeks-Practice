
class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int[] visitTime = new int[V];
        Arrays.fill(visitTime, -1);

        int timer = 0;
        int maxCycle = -1;

        for (int i = 0; i < V; i++) {

            if (visitTime[i] != -1) {
                continue;
            }

            int curr = i;
            int startTime = timer;

            while (curr != -1 && visitTime[curr] == -1) {

                visitTime[curr] = timer++;

                if (adj.get(curr).isEmpty()) {
                    curr = -1;
                } else {
                    curr = adj.get(curr).get(0);
                }
            }

            if (curr != -1 && visitTime[curr] >= startTime) {

                int cycleLength = timer - visitTime[curr];

                maxCycle = Math.max(maxCycle, cycleLength);
            }
        }

        return maxCycle;
    }
}
