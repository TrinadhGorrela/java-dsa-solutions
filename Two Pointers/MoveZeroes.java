/**
 * 283. Move Zeroes
 * Difficulty: Easy | Tags: Array, Two Pointers
 * https://leetcode.com/problems/move-zeroes/
 *
 * Pattern: Stable In-Place Zero Partition
 *
 * Key insight: Copy each non-zero to the write pointer's position, then clear the original slot
 * when it differs from the write position. This preserves the relative order of non-zero elements
 * without an explicit swap.
 *
 * Time Complexity: O(N) - One pass; write index only advances, never retreats
 *
 * Space Complexity: O(1) - Two index variables, in-place on input array
 *
 * Edge Cases Handled: No zeros in array (values copied in place), all zeros (no writes execute),
 * leading zeros, trailing zeros, zeros interleaved with non-zeros throughout
 */
class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int in = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[in] = nums[i];

                if (in != i) {
                    nums[i] = 0;
                }
                
                in++;
            }
        }
    }
}
