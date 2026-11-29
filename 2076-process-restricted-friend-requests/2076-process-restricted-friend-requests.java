
class Solution {

    int[] parent;

    // Find the ultimate parent
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union two groups
    void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px != py) {
            parent[px] = py;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        // Initially, everyone belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Process each friend request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean canBeFriends = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int x = find(restriction[0]);
                int y = find(restriction[1]);

                // Joining these groups violates a restriction
                if ((x == pu && y == pv) ||
                    (x == pv && y == pu)) {

                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                union(pu, pv);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
