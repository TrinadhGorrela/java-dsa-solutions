/**
 * 4. Median of Two Sorted Arrays
 * Difficulty: Hard | Tags: Array, Binary Search, Divide and Conquer
 * https://leetcode.com/problems/median-of-two-sorted-arrays/
 *
 * Pattern: Binary Search on Partition (Shorter Array)
 *
 * Key insight: Split both arrays so the left halves hold (n1 + n2 + 1) / 2 elements and every left
 * value <= every right value; then the median is max(left), or the average of max(left) and
 * min(right) for even length. Sorting makes partition validity monotonic in the shorter array's
 * cut, so binary search finds it directly.
 *
 * Time Complexity: O(log(min(n1, n2))) - Binary search over the cut in the shorter array.
 *
 * Space Complexity: O(1) - Only scalar bounds and sentinels; the single swap recursion is one tail
 * call.
 *
 * Edge Cases Handled: one empty array (Integer.MIN_VALUE / MAX_VALUE sentinels), unequal lengths
 * (swaps so nums1 is shorter), odd and even total lengths, duplicates, negative numbers; does not
 * guard against both arrays empty, and the even-length int sum may overflow.
 */
class MedianOfTwoSortedArrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        if (n1 > n2) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int low = 0;
        int high = n1;
        int totalLeft = (n1 + n2 + 1) / 2;

        while (low <= high) {
            int part1 = (low + high) >> 1;
            int part2 = totalLeft - part1;

            int left1 = part1 - 1 >= 0 ? nums1[part1 - 1] : Integer.MIN_VALUE;
            int left2 = part2 - 1 >= 0 ? nums2[part2 - 1] : Integer.MIN_VALUE;
            int right1 = part1 < n1 ? nums1[part1] : Integer.MAX_VALUE;
            int right2 = part2 < n2 ? nums2[part2] : Integer.MAX_VALUE;

            if (left1 <= right2 && left2 <= right1) {
                if ((n1 + n2) % 2 == 0) {
                    return (double) (Math.max(left1, left2) + Math.min(right1, right2)) / 2;
                }

                return Math.max(left1, left2);
            } else if (left1 > right2) {
                high = part1 - 1;
            } else {
                low = part1 + 1;
            }
        }

        return 0;
    }
}
