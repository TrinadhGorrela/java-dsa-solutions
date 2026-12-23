/**
 * 174. Dungeon Game
 * Difficulty: Hard | Tags: Array, Dynamic Programming, Matrix
 * https://leetcode.com/problems/dungeon-game/
 *
 * Pattern: Dynamic Programming (Bottom-Up, Reverse Grid Path)
 *
 * Key insight: Compute the minimum HP needed on arrival by working backward from the princess. The
 * required health at a cell is min(required right, required down) minus dungeon[i][j], clamped to 1
 * so the knight is always alive upon entering.
 *
 * Time Complexity: O(R * C) - Visits every cell of the R x C grid exactly once.
 *
 * Space Complexity: O(R * C) - Stores a DP table the same size as the dungeon grid.
 *
 * Edge Cases Handled: 1x1 grid, rectangular grids, rooms with positive/negative/zero values, and
 * large damage or healing values; assumes a non-empty grid per problem constraints.
 */
class DungeonGame {
    public int calculateMinimumHP(int[][] dungeon) {
        int rows = dungeon.length;
        int cols = dungeon[0].length;
        int[][] dp = new int[rows][cols];

        for (int i = rows - 1; i >= 0; i--) {
            for (int j = cols - 1; j >= 0; j--) {
                int minHp = 0;

                if (rows - 1 == i && cols - 1 == j) {
                    minHp = 1 - dungeon[i][j];
                } else if (rows - 1 == i) {
                    minHp = dp[i][j + 1] - dungeon[i][j];
                } else if (cols - 1 == j) {
                    minHp = dp[i + 1][j] - dungeon[i][j];
                } else {
                    minHp = Math.min(dp[i][j + 1], dp[i + 1][j]) - dungeon[i][j];
                }

                dp[i][j] = minHp <= 0 ? 1 : minHp;
            }
        }

        return dp[0][0];
    }
}
