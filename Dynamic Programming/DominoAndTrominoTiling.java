/**
 * 790. Domino and Tromino Tiling
 * Difficulty: Medium | Tags: Dynamic Programming
 * https://leetcode.com/problems/domino-and-tromino-tiling/
 *
 * Pattern: Bottom-up DP (State Machine / Tiling Recurrence)
 *
 * Key insight: Track three states per column - fully tiled, top-missing, and
 * bottom-missing partial - where the two partial states are symmetric. Each
 * state transitions from prior full/partial configurations, so one pass builds
 * all tiling counts up to n.
 *
 * Time Complexity: O(N) - Single pass from 4 to N filling constant-work states
 *
 * Space Complexity: O(N) - DP table of size (N+1) x 3 for the three states
 *
 * Edge Cases Handled: N == 1 and N == 2 base cases returned directly, modulo
 * 1_000_000_007 applied on transitions to prevent integer overflow
 */
class DominoAndTrominoTiling {
    public int numTilings(int n) {
        if (n == 1 || n == 2) {
            return n;
        }

        int[][] dp = new int[n + 1][3];
        int mod = 1_000_000_007;

        dp[1][0] = 1;

        dp[2][0] = 2;
        dp[2][1] = 1;
        dp[2][2] = 1;

        dp[3][0] = 5;
        dp[3][1] = 2;
        dp[3][2] = 2;

        for (int i = 4; i < dp.length; i++) {
            dp[i][0] = (int) (((long) dp[i - 1][0] + dp[i - 1][1] + dp[i - 1][2] + dp[i - 2][0]) % mod);
            dp[i][1] = (int) (((long) dp[i - 1][1] + dp[i - 1][2] + dp[i - 3][1]) % mod);
            dp[i][2] = dp[i][1];
        }

        return dp[n][0];
    }
}
