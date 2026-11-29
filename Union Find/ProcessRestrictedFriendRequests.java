/**
 * 2076. Process Restricted Friend Requests
 * Difficulty: Hard | Tags: Union-Find, Graph Theory
 * https://leetcode.com/problems/process-restricted-friend-requests/
 *
 * Pattern: Union-Find (DSU with Component-Wise Restriction Validation)
 *
 * Key insight: Accepted friendships are connected components, so a request (u,
 * v) is legal exactly when no restriction has its endpoints in the current
 * components of u and v. If such a pair existed, merging would place a
 * forbidden pair in one component; if none exists, no restriction is broken
 * because all other component memberships are unchanged.
 *
 * Time Complexity: O(Q * (R + 1) * N) worst case, where Q = requests.length, R
 * = restrictions.length and N = n - each request checks every restriction, and
 * each of the O(R + 1) find() calls can walk up to N parent links because the
 * implementation uses neither path compression nor rank/size
 *
 * Space Complexity: O(N + Q) - parent[] holds one entry per user and the
 * returned boolean[] holds one entry per request; restrictions are streamed
 * from the input array rather than copied
 *
 * Edge Cases Handled: empty restrictions (every request merges), empty requests
 * (empty result), n = 0 with no requests, n = 1 / self-request (same root makes
 * union() a no-op), duplicate requests (also a no-op), duplicate or reversed
 * restrictions, and indirect conflicts (a restriction between any members of
 * the two current components blocks the merge); assumes non-null inputs with
 * valid 0-based IDs in [0, n) - null arrays or out-of-range IDs throw
 */
class ProcessRestrictedFriendRequests {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] res = new boolean[requests.length];
        int[] parent = new int[n];

        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < requests.length; i++) {
            int rootU = find(requests[i][0], parent);
            int rootV = find(requests[i][1], parent);
            boolean isFriend = true;

            for (int j = 0; j < restrictions.length; j++) {
                int rootX = find(restrictions[j][0], parent);
                int rootY = find(restrictions[j][1], parent);

                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    isFriend = false;
                    break;
                }
            }

            if (isFriend) {
                res[i] = true;
                union(requests[i][0], requests[i][1], parent);
            }
        }

        return res;
    }

    private int find(int x, int[] parent) {

        while (parent[x] != x) {
            x = parent[x];
        }

        return x;
    }

    private void union(int a, int b, int[] parent) {
        int rootA = find(a, parent);
        int rootB = find(b, parent);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }
}
