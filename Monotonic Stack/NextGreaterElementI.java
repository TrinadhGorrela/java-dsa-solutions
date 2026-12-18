/**
 * 496. Next Greater Element I
 * Difficulty: Easy | Tags: Array, Hash Table, Stack, Monotonic Stack
 * https://leetcode.com/problems/next-greater-element-i/
 *
 * Pattern: Monotonic Decreasing Stack + Hash Map (Right-to-Left Scan)
 *
 * Key insight: Scanning nums2 right to left, a decreasing stack keeps only candidates that can be
 * the next greater element. Any element at or below the current one is popped because the current
 * element is closer and at least as large, so it can never be the answer for an earlier position.
 * Each index is pushed and popped once, making the scan linear.
 *
 * Time Complexity: O(M + N) - Each nums2 index is pushed/popped once (N), plus one hash-map lookup
 * per nums1 element (M).
 *
 * Space Complexity: O(M + N) - Hash map and stack hold up to N entries from nums2, and the result
 * array holds M entries.
 *
 * Edge Cases Handled: no greater element (stores -1), duplicates (equal values are popped, so they
 * do not qualify), single-element nums2, strictly decreasing nums2 (all -1), last element (empty
 * stack), empty nums1 (empty result); assumes nums1 values are unique and all present in nums2, as
 * constrained.
 */
class NextGreaterElementI {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();

        for (int i = nums2.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums2[stack.peek()] <= nums2[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                map.put(nums2[i], -1);
            } else {
                map.put(nums2[i], nums2[stack.peek()]);
            }

            stack.push(i);
        }

        int[] res = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            res[i] = map.get(nums1[i]);
        }

        return res;
    }
}
