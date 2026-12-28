/**
 * 702950. Row with Max 1s in Rowwise Sorted
 * Difficulty: Medium | Tags: Matrix
 * https://www.geeksforgeeks.org/problems/row-with-max-1s0023/1
 *
 * Pattern: Two-Pointer Staircase Scan (Top-Right Start)
 *
 * Key insight: Rows sorted ascending mean a 0 at (row, col) rules out that entire row up to col
 * (move down), while a 1 makes this the best row so far and lets us try one column further left.
 * Each step permanently discards a row or column, so the scan is linear.
 *
 * Time Complexity: O(R + C) - Each iteration increments row or decrements col, so at most R + C
 * steps before row exits or col becomes negative.
 *
 * Space Complexity: O(1) - Only the row/col cursors and the bestRow index are kept.
 *
 * Edge Cases Handled: Rows of all 1s (stops when col < 0), no 1s anywhere (returns -1), single row
 * or single column, zero-column first row (returns -1); assumes 0/1 entries (any non-1 counts as 0)
 * and no null or zero-row input, since arr[0] is read up front.
 */
class RowWithMax1sInRowwiseSorted {
    public int rowWithMax1s(int[][] arr) {
        int row = 0;
        int col = arr[0].length - 1;
        int bestRow = -1;

        while (row < arr.length && col >= 0) {
            if (arr[row][col] == 1) {
                col--;
                bestRow = row;
            } else {
                row++;
            }
        }

        return bestRow;
    }
}
