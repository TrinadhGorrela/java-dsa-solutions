/**
 * 2256. Minimum Average Difference
 * Difficulty: Medium | Tags: Array, Prefix Sum
 * https://leetcode.com/problems/minimum-average-difference/
 *
 * Pattern: Prefix Sum (Prefix Array + Total-Sum Partition Scan)
 *
 * Key insight: Precomputing prefix sums and the total sum makes each split's
 * left/right average computable in O(1), so one linear scan suffices to find
 * the minimum absolute difference; using strict '>' on updates preserves the
 * smallest index when differences tie.
 *
 * Time Complexity: O(N) - One pass builds prefix sums and a second pass
 * evaluates every split index.
 *
 * Space Complexity: O(N) - Stores a prefix sum array of length n + 1 alongside
 * constant extra variables.
 *
 * Edge Cases Handled: single element (no right partition), last index (right
 * average treated as 0), tie in minimum difference (keeps earliest index),
 * large cumulative sums (uses long to prevent integer overflow), all-zero
 * values.
 */
class MinimumAverageDifference {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n + 1];
        long totalSum = 0;

        for (int i = 0; i < prefixSum.length - 1; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
            totalSum += nums[i];
        }

        int minIn = 0;
        long minDiff = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            long res = 0;

            if (i == n - 1) {
                res = prefixSum[i + 1] / (i + 1);
            } else {
                res = Math.abs((prefixSum[i + 1] / (i + 1)) - (totalSum - prefixSum[i + 1]) / (n - i - 1));
            }

            if (minDiff > res) {
                minDiff = res;
                minIn = i;
            }
        }

        return minIn;
    }
}
