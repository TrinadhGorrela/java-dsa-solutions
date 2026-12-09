/**
 * 2672. Number of Adjacent Elements With the Same Color
 * Difficulty: Medium | Tags: Array
 * https://leetcode.com/problems/number-of-adjacent-elements-with-the-same-color
 * /
 *
 * Pattern: Incremental Counting (Adjacency Maintenance)
 *
 * Key insight: Track only the running number of equal adjacent color pairs and
 * update it locally on each recolor; because a position only touches its two
 * neighbors, removing the old color's contributions before adding the new
 * color's keeps the count correct in O(1) per query.
 *
 * Time Complexity: O(N + Q) - Initializes an N-length color array once, then
 * each of the Q queries updates at most two neighbors in constant time.
 *
 * Space Complexity: O(N) - Stores the color of all N positions plus a Q-length
 * result array.
 *
 * Edge Cases Handled: positions at the boundaries 0 and n - 1 (neighbor checks
 * guarded by in > 0 and in < n - 1), n = 1 where no neighbors exist, recoloring
 * a position with its existing color (old pairs removed then re-added),
 * initially uncolored positions (0 sentinel), and empty or single-element query
 * lists.
 */
class NumberOfAdjacentElementsWithTheSameColor {
    public int[] colorTheArray(int n, int[][] queries) {
        int[] colors = new int[n];
        int[] res = new int[queries.length];
        int count = 0;

        for (int i = 0; i < res.length; i++) {
            int in = queries[i][0];

            if (colors[in] == 0) {
                if (in > 0 && colors[in - 1] == queries[i][1]) {
                    count++;
                }

                if (in < n - 1 && colors[in + 1] == queries[i][1]) {
                    count++;
                }
            } else {
                int oldColor = colors[in];

                if (in > 0 && colors[in - 1] == oldColor) {
                    count--;
                }

                if (in < n - 1 && colors[in + 1] == oldColor) {
                    count--;
                }

                if (in > 0 && colors[in - 1] == queries[i][1]) {
                    count++;
                }

                if (in < n - 1 && colors[in + 1] == queries[i][1]) {
                    count++;
                }
            }

            colors[in] = queries[i][1];

            res[i] = count;
        }

        return res;
    }
}
