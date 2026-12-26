/**
 * 1539. Kth Missing Positive Number
 * Difficulty: Easy | Tags: Array, Binary Search
 * https://leetcode.com/problems/kth-missing-positive-number/
 *
 * Pattern: Binary Search (First Index Where Missing Count >= K)
 *
 * Key insight: For a strictly increasing positive array, arr[i] - i - 1 counts the missing
 * positives before arr[i], so this count is non-decreasing and binary-searchable. At the first
 * index left with count >= k, exactly left array values precede the answer, hence the kth missing
 * number is left + k.
 *
 * Time Complexity: O(log N) - Binary search halves the index range each iteration
 *
 * Space Complexity: O(1) - Only a few integer locals (left, right, mid, missingCount)
 *
 * Edge Cases Handled: empty array (returns k), k smaller than the first gap, k larger than all gaps
 * (answer past arr's last element), arrays with no missing values; assumes strictly increasing
 * positive input and does not handle null (NPE on length)
 */
class KthMissingPositiveNumber {
    public int findKthPositive(int[] arr, int k) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int missingCount = arr[mid] - mid - 1;

            if (missingCount < k) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left + k;
    }
}
