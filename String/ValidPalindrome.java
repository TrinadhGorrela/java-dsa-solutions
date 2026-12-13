/**
 * 125. Valid Palindrome
 * Difficulty: Easy | Tags: Two Pointers, String
 * https://leetcode.com/problems/valid-palindrome/
 *
 * Pattern: Sanitize + Two Pointers
 *
 * Key insight: Normalize case and strip non-alphanumeric chars, then compare characters from both
 * ends moving inward.
 *
 * Time Complexity: O(N) - Regex replace, toLowerCase, and the two-pointer scan each take linear
 * time
 *
 * Space Complexity: O(N) - Intermediate sanitized string
 *
 * Edge Cases Handled: Empty/all-whitespace input, all punctuation, mixed-case letters, digits mixed
 * with letters, single-character string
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
