/**
 * 1901. Find a Peak Element II
 * Difficulty: Medium | Tags: Array, Binary Search, Matrix
 * https://leetcode.com/problems/find-a-peak-element-ii/
 *
 * Pattern: Binary Search over Rows (Row-Maximum Column Scan)
 *
 * Key insight: A row's maximum dominates every cell in its row, so if it is not a 2D peak a
 * strictly larger neighbor must lie directly above or below it. Following that larger neighbor
 * guarantees a peak in the chosen half of the rows, enabling binary search.
 *
 * Time Complexity: O(C log R) - Each of O(log R) iterations scans C columns to locate the row
 * maximum, plus O(1) vertical neighbor checks.
 *
 * Space Complexity: O(1) - Uses row bounds, a max-column scan, and the two-element result.
 *
 * Edge Cases Handled: Single-row and single-column matrices, peaks on the top or bottom boundary
 * (out-of-range neighbors use -1), integer-safe midpoint, row-max ties (first max kept); the -1
 * sentinel assumes non-negative values, null/empty input is not guarded, and {-1, -1} is an
 * unreachable fallback for valid input.
 */
class FindAPeakElementII {
    public int[] findPeakGrid(int[][] mat) {
        int topRow = 0;
        int bottomRow = mat.length - 1;

        while (topRow <= bottomRow) {
            int mid = topRow + (bottomRow - topRow) / 2;
            int col = findMaxCol(mat, mid);

            int top = mid - 1 >= 0 ? mat[mid - 1][col] : -1;
            int bottom = mid + 1 < mat.length ? mat[mid + 1][col] : -1;

            if (mat[mid][col] > top && mat[mid][col] > bottom) {
                return new int[] { mid, col };
            } else if (mat[mid][col] > top) {
                topRow = mid + 1;
            } else {
                bottomRow = mid - 1;
            }

        }

        return new int[] { -1, -1 };
    }

    private int findMaxCol(int[][] mat, int row) {
        int max = Integer.MIN_VALUE;
        int maxCol = -1;

        for (int i = 0; i < mat[0].length; i++) {
            if (max < mat[row][i]) {
                max = mat[row][i];
                maxCol = i;
            }
        }

        return maxCol;
    }
}
