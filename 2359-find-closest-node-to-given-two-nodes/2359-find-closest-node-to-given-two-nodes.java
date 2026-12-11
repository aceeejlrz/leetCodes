class Solution {
    public int closestMeetingNode(int[] edges, int node1, int node2) {
        int n = edges.length;

        // Distances from each start node to every reachable node
        int[] dist1 = getDistances(edges, node1);
        int[] dist2 = getDistances(edges, node2);

        int answer = -1;
        int best = Integer.MAX_VALUE; // smallest max-distance found so far

        for (int i = 0; i < n; i++) {
            // Node must be reachable from both starts
            if (dist1[i] == -1 || dist2[i] == -1) {
                continue;
            }

            int worst = Math.max(dist1[i], dist2[i]);

            // Strict comparison keeps the smallest index on ties
            if (worst < best) {
                best = worst;
                answer = i;
            }
        }

        return answer;
    }

    // Walks the single outgoing path from start, recording distances (-1 = unreachable)
    private int[] getDistances(int[] edges, int start) {
        int[] dist = new int[edges.length];
        Arrays.fill(dist, -1);

        int current = start;
        int steps = 0;

        // Stop at a dead end or when we revisit a node (cycle)
        while (current != -1 && dist[current] == -1) {
            dist[current] = steps++;
            current = edges[current];
        }

        return dist;
    }
}