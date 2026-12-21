/**
 * 1926. Nearest Exit from Entrance in Maze
 * Difficulty: Medium | Tags: Array, Breadth-First Search, Matrix
 * https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/
 *
 * Pattern: Breadth-First Search (Level Order)
 *
 * Key insight: Each BFS level is one step farther from the entrance, so the first boundary cell
 * reached is necessarily the nearest exit; unweighted edges make this distance minimal.
 *
 * Time Complexity: O(M * N) - Each cell is enqueued and checked at most once.
 *
 * Space Complexity: O(M * N) - The visited matrix and queue can hold every cell.
 *
 * Edge Cases Handled: Walls block traversal; entrance is not an exit; no reachable exit returns -1,
 * and single-cell or fully enclosed mazes terminate correctly.
 */
class NearestExitFromEntranceInMaze {
    public int nearestExit(char[][] maze, int[] entrance) {
        Queue<int[]> queue = new ArrayDeque<>();
        int[][] dirs = { { 0, -1 }, { -1, 0 }, { 0, 1 }, { 1, 0 } };
        boolean[][] visited = new boolean[maze.length][maze[0].length];

        visited[entrance[0]][entrance[1]] = true;
        queue.add(entrance);
        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            while (size-- != 0) {
                int[] curr = queue.poll();

                for (int[] dir : dirs) {
                    int newRow = curr[0] + dir[0];
                    int newCol = curr[1] + dir[1];

                    if (newRow >= 0 && newRow < maze.length && newCol >= 0 && newCol < maze[0].length
                            && !visited[newRow][newCol] && maze[newRow][newCol] == '.') {
                        visited[newRow][newCol] = true;
                        queue.add(new int[] { newRow, newCol });

                        if (newRow == 0 || newRow == maze.length - 1 || newCol == 0 || newCol == maze[0].length - 1) {
                            return steps + 1;
                        }
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}
