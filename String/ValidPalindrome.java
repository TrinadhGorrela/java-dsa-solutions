/**
 * 125. Valid Palindrome
 * Difficulty: Easy | Tags: Two Pointers, String
 * https://leetcode.com/problems/valid-palindrome/
 *
 * Pattern: Sanitize + Compare with Reverse
 *
 * Key insight: Leverage StringBuilder.reverse() as a one-liner palindrome check
 * after normalizing case and stripping non-alnum chars via regex, trading a
 * short auxiliary string for simplicity.
 *
 * Time Complexity: O(N) - Regex replace, toLowerCase, and reverse each scan the
 * string once
 *
 * Space Complexity: O(N) - Three intermediate char buffers (lowercase, cleaned,
 * reversed)
 *
 * Edge Cases Handled: Empty/all-whitespace input, all punctuation, mixed-case
 * letters, digits mixed with letters, single-character string
 */
class ValidPalindrome {
    public boolean isPalindrome(String s) {
        String t = s.toLowerCase();
        t = t.replaceAll("[^a-z0-9]", "");

        int left = 0;
        int right = t.length() - 1;

        while (left < right) {
            if (t.charAt(left) != t.charAt(right)) {
                return false;
            }
            
            left++;
            right--;
        }

        return true;
    }
}
