/**
 * 611. Valid Triangle Number
 * Difficulty: Medium | Tags: Array, Two Pointers, Binary Search, Greedy,
 * Sorting
 * https://leetcode.com/problems/valid-triangle-number/
 *
 * Pattern: Two Pointers (Sorted Array) + Greedy
 *
 * Key insight: After sorting, fix the largest side nums[i] and scan the smaller
 * sides with two pointers; because the array is sorted, once nums[left] +
 * nums[right] > nums[i], every pair from left through right - 1 paired with
 * right also forms a valid triangle, so we add right - left at once and shrink
 * right, keeping each fixed-i scan linear.
 *
 * Time Complexity: O(N^2) - The O(N log N) sort is dominated by the nested
 * two-pointer scan performed for each possible largest side.
 *
 * Space Complexity: O(1) - Sorts in place and uses only two pointers plus a
 * counter (ignoring the sort's internal recursion stack).
 *
 * Edge Cases Handled: empty or fewer-than-3-element input (returns 0),
 * zero-length "sides" rejected by the strict > comparison, duplicate values,
 * already-sorted or arbitrarily unsorted input, and single/two-element arrays;
 * only safe for non-negative side lengths as required by the constraints.
 */
class ValidTriangleNumber {
    public int triangleNumber(int[] nums) {
        int count = 0;
        Arrays.sort(nums);

        for (int i = nums.length - 1; i >= 0; i--) {
            int left = 0;
            int right = i - 1;

            while (left < right) {
                int len = nums[left] + nums[right];

                if (len > nums[i]) {
                    count += right - left;
                    right--;
                } else {
                    left++;
                }
            }
        }

        return count;
    }
}
