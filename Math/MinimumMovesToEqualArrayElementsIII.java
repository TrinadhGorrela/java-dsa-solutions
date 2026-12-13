/**
 * 3736. Minimum Moves to Equal Array Elements III
 * Difficulty: Easy | Tags: Array, Math
 * https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/
 *
 * Pattern: Array Traversal + Math (Maximum as Target)
 *
 * Key insight: The optimal target is the current maximum, so the answer is the sum of |max - num|
 * over all elements. Because no element can exceed the maximum without extra cost, raising every
 * smaller element exactly up to the max is optimal.
 *
 * Time Complexity: O(N) - Two linear passes: one to find the maximum and one to sum the absolute
 * differences.
 *
 * Space Complexity: O(1) - Only scalar accumulators are used.
 *
 * Edge Cases Handled: empty or null input (returns 0), single element (returns 0), all elements
 * already equal (returns 0), zero and negative values (max initialized to nums[0])
 */
class MinimumMovesToEqualArrayElementsIII {
    public int minMoves(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int max = nums[0];

        for (int num : nums) {
            max = Math.max(num, max);
        }

        int res = 0;

        for (int num : nums) {
            res += Math.abs(max - num);
        }

        return res;
    }
}
