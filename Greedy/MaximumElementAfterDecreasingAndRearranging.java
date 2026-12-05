/**
 * 1846. Maximum Element After Decreasing and Rearranging
 * Difficulty: Medium | Tags: Array, Greedy, Sorting
 * https://leetcode.com/problems/maximum-element-after-decreasing-and-rearrangin
 * g/
 *
 * Pattern: Greedy + Sorting (Adjacent Difference Constraint)
 *
 * Key insight: After sorting, the best way to maximize values is to keep the
 * array nondecreasing and enforce arr[0] == 1 with |arr[i] - arr[i-1]| <= 1;
 * since values can only be decreased, capping each element to arr[i-1] + 1
 * preserves feasibility while allowing growth of at most 1 per step.
 *
 * Time Complexity: O(N log N) - Dominated by sorting the array; the linear scan
 * is O(N).
 *
 * Space Complexity: O(log N) - In-place rearrangement with O(log N) sort stack
 * space (primitives).
 *
 * Edge Cases Handled: First element not 1, single element, large gaps requiring
 * clamping, duplicates/all-same values, already-valid arrays
 */
class MaximumElementAfterDecreasingAndRearranging {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        int max = 1;
        Arrays.sort(arr);

        if (arr[0] != 1) {
            arr[0] = 1;
        }

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - arr[i - 1] > 1) {
                arr[i] = arr[i - 1] + 1;
            }

            max = Math.max(max, arr[i]);
        }

        return max;
    }
}
