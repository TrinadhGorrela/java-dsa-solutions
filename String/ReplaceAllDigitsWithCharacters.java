/**
 * 1844. Replace All Digits with Characters
 * Difficulty: Easy | Tags: String
 * https://leetcode.com/problems/replace-all-digits-with-characters/
 *
 * Pattern: Pair-Wise Shift Transformation
 *
 * Key insight: Process the string as letter/digit pairs in-place on a char array: for each digit at
 * an odd index, replace it with (previous letter + digit value). An odd-length trailing letter
 * remains unchanged.
 *
 * Time Complexity: O(n) - Each digit index processed once in the step-2 loop.
 *
 * Space Complexity: O(n) - Char array copy of the input string.
 *
 * Edge Cases Handled: single character input (no digit to shift), odd-length string (final letter
 * left unchanged), digit '0' (shifts to the same character)
 */
class ReplaceAllDigitsWithCharacters {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }

        return new String(arr);
    }
}
