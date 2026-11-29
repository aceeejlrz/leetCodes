class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i; // everyone starts in their own group
        }

        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int a = find(parent, requests[j][0]);
            int b = find(parent, requests[j][1]);

            // Already in the same group, or merging breaks no restriction
            if (a == b || canMerge(parent, restrictions, a, b)) {
                parent[a] = b;
                result[j] = true;
            }
        }

        return result;
    }

    // Returns false if joining groups a and b would connect a restricted pair
    private boolean canMerge(int[] parent, int[][] restrictions, int a, int b) {
        for (int[] restriction : restrictions) {
            int x = find(parent, restriction[0]);
            int y = find(parent, restriction[1]);

            if ((x == a && y == b) || (x == b && y == a)) {
                return false;
            }
        }
        return true;
    }

    // Returns the root of the node's group, compressing the path along the way
    private int find(int[] parent, int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]]; // path halving
            node = parent[node];
        }
        return node;
    }
}