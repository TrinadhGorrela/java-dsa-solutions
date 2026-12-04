/**
 * 3884. First Matching Character From Both Ends
 * Difficulty: Easy | Tags: Two Pointers, String
 * https://leetcode.com/problems/first-matching-character-from-both-ends/
 *
 * Pattern: Two Pointers (Converging from Both Ends)
 *
 * Key insight: The closest matching pair to the left is exactly the first
 * mirror pair encountered when moving `left` inward from 0 and `right` inward
 * from the end together, so returning `left` at the first character match
 * guarantees the smallest valid index. If the pointers meet before any match,
 * no mirror pair exists.
 *
 * Time Complexity: O(N) - Each iteration advances `left` and retreats `right`,
 * so at most N/2 pairs are compared once; single-character indexing makes each
 * step constant time.
 *
 * Space Complexity: O(1) - Only two integer pointers are used, independent of
 * input length.
 *
 * Edge Cases Handled: null/empty input (loop never runs, returns -1; null would
 * throw); single character (matches itself, returns 0); odd-length strings
 * (middle character compares equal to itself); even-length strings; no matching
 * pair anywhere (returns -1); first matching pair located at the outer ends.
 */
class FirstMatchingCharacterFromBothEnds {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left <= right) {
            if (s.charAt(left) == s.charAt(right)) {
                return left;
            }

            left++;
            right--;
        }

        return -1;
    }
}
