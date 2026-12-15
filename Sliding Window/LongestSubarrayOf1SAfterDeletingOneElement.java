/**
 * 1493. Longest Subarray of 1's After Deleting One Element
 * Difficulty: Medium | Tags: Array, Dynamic Programming, Sliding Window
 * https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/
 *
 * Pattern: Sliding Window (Variable Size, At Most One Zero)
 *
 * Key insight: Keep a window with at most one 0; because both pointers only move forward, each
 * index enters and leaves once. The valid length is window size minus zeros inside (the deleted
 * element), and an all-1s array must still delete one element.
 *
 * Time Complexity: O(N) - Each element is visited at most twice by the left and right pointers.
 *
 * Space Complexity: O(1) - Uses only constant extra counters.
 *
 * Edge Cases Handled: All-ones array, all-zeros array, single-element input, zero at boundaries,
 * and mixed binary arrays.
 */
class LongestSubarrayOf1SAfterDeletingOneElement {
    public int longestSubarray(int[] nums) {
        int zeros = 0;
        int left = 0;
        int max = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeros++;
            }

            while (zeros > 1) {
                if (nums[left] == 0) {
                    zeros--;
                }

                left++;
            }

            max = Math.max(max, right - left + 1 - zeros);
        }

        return max == nums.length ? max - 1 : max;
    }
}
