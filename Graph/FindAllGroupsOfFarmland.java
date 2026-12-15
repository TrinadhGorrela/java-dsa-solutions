/**
 * 1992. Find All Groups of Farmland
 * Difficulty: Medium | Tags: Array, Depth-First Search, Breadth-First Search, Matrix
 * https://leetcode.com/problems/find-all-groups-of-farmland/
 *
 * Pattern: Matrix Scan + BFS Flood Fill (Rectangle Discovery)
 *
 * Key insight: Each farmland group is a rectangle separated by forest, so the first unvisited land
 * cell in row-major scan is a group's top-left corner. BFS from it visits the whole connected
 * group, and the bottom-right corner is the last cell dequeued (farthest from the top-left).
 *
 * Time Complexity: O(M * N) - Every cell is scanned once and each land cell is enqueued once.
 *
 * Space Complexity: O(M * N) - Uses a visited matrix and a BFS queue in the worst case.
 *
 * Edge Cases Handled: Single-cell farmland, single row/column, full farmland grid, no farmland,
 * multiple separated rectangles. Empty grid is not guarded (LeetCode guarantees non-empty).
 */
class FindAllGroupsOfFarmland {
    public int[][] findFarmland(int[][] land) {
        List<int[]> list = new ArrayList<>();
        boolean[][] visited = new boolean[land.length][land[0].length];

        for (int r = 0; r < land.length; r++) {
            for (int c = 0; c < land[r].length; c++) {
                if (land[r][c] == 1 && !visited[r][c]) {
                    visited[r][c] = true;
                    int[] bottomRight = bfs(land, visited, r, c);

                    list.add(new int[] { r, c, bottomRight[0], bottomRight[1] });
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }

    private int[] bfs(int[][] land, boolean[][] visited, int row, int col) {
        Queue<int[]> queue = new ArrayDeque<>();
        int[][] dirs = { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };
        queue.add(new int[] { row, col });
        int lastRow = 0;
        int lastCol = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            while (size-- != 0) {
                int[] curr = queue.poll();

                lastRow = curr[0];
                lastCol = curr[1];

                for (int[] dir : dirs) {
                    int newRow = dir[0] + curr[0];
                    int newCol = dir[1] + curr[1];

                    if (newRow >= 0 && newRow < land.length && newCol >= 0 && newCol < land[0].length
                            && !visited[newRow][newCol] && land[newRow][newCol] == 1) {
                        visited[newRow][newCol] = true;
                        queue.add(new int[] { newRow, newCol });
                    }
                }
            }
        }

        return new int[] { lastRow, lastCol };
    }
}
