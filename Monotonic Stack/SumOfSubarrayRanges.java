/**
 * 2104. Sum of Subarray Ranges
 * Difficulty: Medium | Tags: Array, Stack, Monotonic Stack
 * https://leetcode.com/problems/sum-of-subarray-ranges/
 *
 * Pattern: Brute Force Enumeration (Nested Loops Over All Subarrays)
 *
 * Key insight: Each subarray's range is max - min; extending the end updates both extrema in O(1).
 * Summing over all start/end pairs yields the total without rescanning each window.
 *
 * Time Complexity: O(N^2) - Two nested loops enumerate all N(N+1)/2 subarrays with O(1) work each
 *
 * Space Complexity: O(1) - Only a fixed set of scalar variables (sum, min, max, i, j)
 *
 * Edge Cases Handled: Empty input (returns 0), single element and all-same input (returns 0),
 * negative numbers (MAX/MIN initialization), and large totals via a long accumulator; null input is
 * not handled (NPE); max - min uses int arithmetic, so only int-sized ranges are safe; extreme
 * ranges beyond int would overflow before the long sum.
 */
class SumOfSubarrayRanges {
    public long subArrayRanges(int[] nums) {
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            for (int j = i; j < nums.length; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += max - min;
            }
        }

        return sum;
    }
}
