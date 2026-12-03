/**
 * 594. Longest Harmonious Subsequence
 * Difficulty: Easy | Tags: Array, Hash Table, Sliding Window, Sorting, Counting
 * https://leetcode.com/problems/longest-harmonious-subsequence/
 *
 * Pattern: Frequency Counting + Sorted Distinct-Key Scan
 *
 * Key insight: A harmonious subsequence uses exactly two values differing by 1,
 * so keeping all occurrences of such a pair is always longest. Sorting distinct
 * keys makes every valid pair adjacent, so one scan checks all candidates.
 *
 * Time Complexity: O(N + U log U), U = distinct values - Counting is O(N),
 * sorting keys is O(U log U), and the adjacent-key scan is O(U).
 *
 * Space Complexity: O(U) - HashMap and sorted key list store one entry per
 * distinct value.
 *
 * Edge Cases Handled: empty array returns 0; single-element and all-identical
 * arrays return 0; duplicate values are aggregated by frequency; negative and
 * extreme int keys are compared safely with long subtraction; null input is not
 * handled.
 */
class LongestHarmoniousSubsequence {
    public int findLHS(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        List<Integer> keys = new ArrayList<>(freq.keySet());
        Collections.sort(keys);
        int maxLen = 0;

        for (int i = 1; i < keys.size(); i++) {
            if ((long) keys.get(i) - keys.get(i - 1) == 1) {
                maxLen = Math.max(maxLen, freq.get(keys.get(i - 1)) + freq.get(keys.get(i)));
            }
        }

        return maxLen;
    }
}
