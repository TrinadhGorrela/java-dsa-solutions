/**
 * 1844. Replace All Digits with Characters
 * Difficulty: Easy | Tags: String
 * https://leetcode.com/problems/replace-all-digits-with-characters/
 *
 * Pattern: Pair-Wise Shift Transformation
 *
 * Key insight: Process the string in letter/digit pairs: for each pair (letter,
 * digit), append the letter as-is then the shifted character (letter + digit
 * value). An odd-length trailing letter is appended without a following digit.
 *
 * Time Complexity: O(n) - Each character processed once in the step-2 loop.
 *
 * Space Complexity: O(n) - StringBuilder holds the full output.
 *
 * Edge Cases Handled: single character input (no digit to shift), odd-length
 * string (final letter appended alone), digit '0' (shifts to the same
 * character)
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
