/**
 * 918. Maximum Sum Circular Subarray
 * Difficulty: Medium | Tags: Array, Divide and Conquer, Dynamic Programming,
 * Queue, Monotonic Queue
 * https://leetcode.com/problems/maximum-sum-circular-subarray/
 *
 * Pattern: Kadane's Algorithm (Max & Min Subarray in One Pass)
 *
 * Key insight: The maximum circular subarray is either the standard maximum
 * subarray, or the total sum minus the minimum subarray (the wrap-around case).
 * When all numbers are negative, total-minSub would yield an invalid empty
 * wrap, so the maximum subarray answer is returned instead.
 *
 * Time Complexity: O(N) - Single linear scan computes total, max subarray, and
 * min subarray simultaneously.
 *
 * Space Complexity: O(1) - Uses only a fixed set of integer accumulators.
 *
 * Edge Cases Handled: All-negative array, single-element array, wrap-around
 * optimal case, non-wrap optimal case, mixed positive/negative values
 */
class MaximumSumCircularSubarray {
    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;

        int currMax = 0;
        int currMin = 0;
        int minSub = nums[0];
        int maxSub = nums[0];

        for (int num : nums) {
            total += num;

            currMax = Math.max(currMax + num, num);
            maxSub = Math.max(currMax, maxSub);

            currMin = Math.min(currMin + num, num);
            minSub = Math.min(currMin, minSub);
        }

        if (maxSub < 0) {
            return maxSub;
        }

        return Math.max(maxSub, total - minSub);
    }
}
