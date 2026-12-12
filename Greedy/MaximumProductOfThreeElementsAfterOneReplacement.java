/**
 * 3732. Maximum Product of Three Elements After One Replacement
 * Difficulty: Medium | Tags: Array, Math, Greedy, Sorting
 * https://leetcode.com/problems/maximum-product-of-three-elements-after-one-rep
 * lacement/
 *
 * Pattern: Sorting + Greedy (Sign-Aware Extreme-Pair Selection)
 *
 * Key insight: One element can always be replaced by a value of magnitude
 * 100000 whose sign is chosen to make the product positive, so the answer is
 * 100000 times the best signed product of two original elements. After sorting,
 * only three pairs can win — the two smallest (negative×negative gives a large
 * positive), the two largest, and min×max — so a constant number of candidates
 * suffices.
 *
 * Time Complexity: O(N log N) - Dominated by Arrays.sort; the constant number
 * of multiplications afterward is O(1).
 *
 * Space Complexity: O(1) - Only a few long scalars are used and the array is
 * sorted in place (ignoring the sort's internal recursion stack).
 *
 * Edge Cases Handled: negative numbers (sign check flips the 100000 replacement
 * so the product stays maximal), zero products (×-100000 leaves 0), all-equal
 * and already-sorted input, and pair-product overflow (long casts applied
 * before multiplication); assumes at least 3 elements, so shorter arrays would
 * go out of bounds.
 */
class MaximumProductOfThreeElementsAfterOneReplacement {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        long twoSmallestPro = (long) nums[0] * nums[1];
        long twoLargestPro = (long) nums[nums.length - 1] * nums[nums.length - 2];
        long minMaxPro = (long) nums[0] * nums[nums.length - 1];

        twoSmallestPro = twoSmallestPro > 0 ? twoSmallestPro * 100000 : twoSmallestPro * -100000;
        twoLargestPro = twoLargestPro > 0 ? twoLargestPro * 100000 : twoLargestPro * -100000;
        minMaxPro = minMaxPro > 0 ? minMaxPro * 100000 : minMaxPro * -100000;

        return Math.max(twoSmallestPro, Math.max(twoLargestPro, minMaxPro));
    }
}
