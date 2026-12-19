/**
 * 1961. Check If String Is a Prefix of Array
 * Difficulty: Easy | Tags: Array, Two Pointers, String
 * https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 *
 * Pattern: Incremental Prefix Accumulation (StringBuilder + Early Exit)
 *
 * Key insight: Concatenate words one at a time and compare only at word boundaries, since a valid
 * prefix can only be formed where a word ends. Because the prefix only grows, once it is longer
 * than s no later word can bring it back, so we stop.
 *
 * Time Complexity: O(N*M) - Each of the N appended words rebuilds and compares the growing prefix
 * via toString() (up to M = s.length() chars); with non-empty words N <= M, so the worst case is
 * O(M^2).
 *
 * Space Complexity: O(M) - The StringBuilder retains the accumulated prefix, whose length is
 * bounded by s.length() plus at most one overshooting word.
 *
 * Edge Cases Handled: single-word prefix (immediate match); prefix overshoot past s.length() (early
 * false); s longer than the full concatenation (false after loop); empty s (false on first append);
 * no null checks (null s or words throws NPE).
 */
class CheckIfStringIsAPrefixOfArray {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder prefix = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            prefix.append(words[i]);

            if (prefix.toString().equals(s)) {
                return true;
            }

            if (prefix.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
