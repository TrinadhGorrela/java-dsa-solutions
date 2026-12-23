/**
 * 529. Minesweeper
 * Difficulty: Medium | Tags: Array, Depth-First Search, Breadth-First Search, Matrix
 * https://leetcode.com/problems/minesweeper/
 *
 * Pattern: Breadth-First Search (Flood Reveal)
 *
 * Key insight: A clicked 'E' cell expands only when it has zero adjacent mines; numbered cells
 * become boundaries. BFS with a visited matrix ensures each safe cell is revealed and enqueued at
 * most once, while an immediate mine click is handled separately.
 *
 * Time Complexity: O(R * C) - Each board cell is inspected/enqueued at most once.
 *
 * Space Complexity: O(R * C) - Visited matrix plus the BFS queue in the worst case.
 *
 * Edge Cases Handled: click directly on a mine, 1x1 board, no adjacent mines causing a full flood
 * reveal, cells bordered by mines (no expansion), and rectangular boards.
 */
class Minesweeper {
    public char[][] updateBoard(char[][] board, int[] click) {
        if (board[click[0]][click[1]] == 'M') {
            board[click[0]][click[1]] = 'X';
            return board;
        }

        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[board.length][board[0].length];
        int[][] dirs = { { -1, -1 }, { -1, 0 }, { -1, 1 },
                { 0, -1 }, { 0, 1 },
                { 1, -1 }, { 1, 0 }, { 1, 1 } };

        queue.add(new int[] { click[0], click[1] });
        visited[click[0]][click[1]] = true;

        while (!queue.isEmpty()) {
            int size = queue.size();

            while (size-- != 0) {
                Queue<int[]> neighbors = new ArrayDeque<>();
                int[] curr = queue.poll();
                int count = 0;

                for (int[] dir : dirs) {
                    int row = curr[0] + dir[0];
                    int col = curr[1] + dir[1];

                    if (row >= 0 && row < board.length && col >= 0 && col < board[0].length
                            && board[row][col] == 'M') {
                        count++;
                    }

                    if (row >= 0 && row < board.length && col >= 0 && col < board[0].length
                            && !visited[row][col] && board[row][col] == 'E') {
                        neighbors.add(new int[] { row, col });
                    }
                }

                board[curr[0]][curr[1]] = count == 0 ? 'B' : (char) (count + '0');

                if (count == 0) {
                    for (int[] neighbor : neighbors) {
                        visited[neighbor[0]][neighbor[1]] = true;
                    }

                    queue.addAll(neighbors);
                }
            }
        }

        return board;
    }
}
