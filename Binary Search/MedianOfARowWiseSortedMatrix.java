/**
 * 2387. Median of a Row Wise Sorted Matrix
 * Difficulty: Medium | Tags: Array, Binary Search, Matrix
 * https://leetcode.com/problems/median-of-a-row-wise-sorted-matrix/
 *
 * Pattern: Binary Search on Answer (Value Range) + Per-Row Binary Search
 *
 * Key insight: The median is the smallest value x with at least (rows * cols) / 2 + 1 elements <=
 * x. That predicate is monotonic in x, and sorted rows let us count elements <= x by binary search,
 * so we can binary search the value itself.
 *
 * Time Complexity: O(R * log(C) * log(V)) - R rows, C columns, V = max - min value range; each of
 * the log(V) value guesses binary-searches every row.
 *
 * Space Complexity: O(1) - Only scalar counters and bounds; no auxiliary collections.
 *
 * Edge Cases Handled: single-element matrix, single row or column, duplicate values, negative
 * numbers, non-square matrices; mid avoids lowVal + highVal overflow, though highVal - lowVal can
 * still overflow if the range spans the full int range.
 */
class MedianOfARowWiseSortedMatrix {
    public int matrixMedian(int[][] grid) {
        int lowVal = Integer.MAX_VALUE;
        int highVal = Integer.MIN_VALUE;

        int medianPos = (grid.length * grid[0].length) / 2 + 1;

        for (int i = 0; i < grid.length; i++) {
            lowVal = Math.min(lowVal, grid[i][0]);
            highVal = Math.max(highVal, grid[i][grid[0].length - 1]);
        }

        while (lowVal < highVal) {
            int mid = lowVal + (highVal - lowVal) / 2;
            int count = 0;

            for (int[] row : grid) {
                count += countLessOrEqual(row, mid);
            }

            if (count >= medianPos) {
                highVal = mid;
            } else {
                lowVal = mid + 1;
            }
        }

        return lowVal;
    }

    private int countLessOrEqual(int[] row, int target) {
        int low = 0;
        int high = row.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (row[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }
}
