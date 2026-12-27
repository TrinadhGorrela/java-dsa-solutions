/**
 * 493. Reverse Pairs
 * Difficulty: Hard | Tags: Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment
 * Tree, Merge Sort, Ordered Set, Treap
 * https://leetcode.com/problems/reverse-pairs/
 *
 * Pattern: Merge Sort (Divide and Conquer)
 *
 * Key insight: Once both halves are sorted, for each left element the right-half indices with
 * nums[left] > 2 * nums[right] form a contiguous prefix, so an advancing pointer counts them in
 * amortized linear time per merge. The 2L cast avoids overflow when doubling values.
 *
 * Time Complexity: O(N log N) - Each merge level scans both halves linearly across log N levels
 *
 * Space Complexity: O(N) - Temporary merged array of up to N elements plus O(log N) stack
 *
 * Edge Cases Handled: empty/single-element array (low >= high base case), negative numbers, integer
 * overflow in 2 * nums[right] (via 2L cast), duplicate elements (strict > for counting, <= for
 * merging), already-sorted input (0 pairs); assumes non-null input
 */
class ReversePairs {
    public int reversePairs(int[] nums) {
        return divide(nums, 0, nums.length - 1);
    }

    private int divide(int[] nums, int low, int high) {
        if (low >= high) {
            return 0;
        }

        int count = 0;

        int mid = low + (high - low) / 2;
        count += divide(nums, low, mid);
        count += divide(nums, mid + 1, high);

        count += merge(nums, low, mid, high);

        return count;
    }

    private int merge(int[] nums, int low, int mid, int high) {
        int[] merged = new int[high - low + 1];
        int count = 0;
        int left = low;
        int right = mid + 1;
        int in = 0;

        while (left <= mid && right <= high + 1) {
            while (right <= high && nums[left] > 2L * nums[right]) {
                right++;
            }

            count += right - mid - 1;
            left++;
        }

        left = low;
        right = mid + 1;

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                merged[in++] = nums[left++];
            } else {
                merged[in++] = nums[right++];
            }
        }

        while (left <= mid) {
            merged[in++] = nums[left++];
        }

        while (right <= high) {
            merged[in++] = nums[right++];
        }

        for (int i = 0; i < merged.length; i++) {
            nums[low++] = merged[i];
        }

        return count;
    }
}
