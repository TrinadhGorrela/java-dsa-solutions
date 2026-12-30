/**
 * 2053. Kth Distinct String in an Array
 * Difficulty: Easy | Tags: Array, Hash Table, String, Counting
 * https://leetcode.com/problems/kth-distinct-string-in-an-array/
 *
 * Pattern: Hash Map Frequency Counting + Ordered Linear Scan
 *
 * Key insight: A string is distinct exactly when its frequency is 1. Counting all frequencies
 * first, then rescanning arr in original order while decrementing k on each distinct string,
 * returns the kth one in encounter order.
 *
 * Time Complexity: O(N) - Two linear passes over arr with expected O(1) hash map operations for
 * insertion and lookup.
 *
 * Space Complexity: O(U) - HashMap holds one entry per unique string, U <= N, so worst-case linear
 * in the array length.
 *
 * Edge Cases Handled: Fewer than k distinct strings (or all duplicates) returns an empty string;
 * empty array returns empty string; duplicate values are skipped; relies on original array order;
 * assumes k >= 1 per problem constraints.
 */
class KthDistinctStringInAnArray {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        for (int i = 0; i < arr.length; i++) {
            if (freq.get(arr[i]) == 1) {
                k--;
            }

            if (k == 0) {
                return arr[i];
            }
        }

        return "";
    }
}
