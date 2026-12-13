/**
 * 1768. Merge Strings Alternately
 * Difficulty: Easy | Tags: Two Pointers, String
 * https://leetcode.com/problems/merge-strings-alternately/
 *
 * Pattern: Two Pointers (Parallel Traversal)
 *
 * Key insight: Two indices advance through the words, and the parity of the result length decides
 * whose turn it is (even -> word1, odd -> word2). Once one word is exhausted, the remaining tail of
 * the other is appended directly, so no character is ever revisited.
 *
 * Time Complexity: O(N + M) - Each character of both words is appended exactly once in one pass.
 *
 * Space Complexity: O(N + M) - The StringBuilder holds the full merged result, scaling with the
 * total input length.
 *
 * Edge Cases Handled: unequal lengths (leftover tail of the longer word drained), one empty string
 * (the parallel loop is skipped and only the other word is appended), both empty (returns "").
 * Assumes non-null inputs; there is no explicit null check.
 */
class MergeStringsAlternately {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res = new StringBuilder();
        int ptr1 = 0;
        int ptr2 = 0;

        while (ptr1 < word1.length() && ptr2 < word2.length()) {
            if (res.length() % 2 == 0) {
                res.append(word1.charAt(ptr1++));
            } else {
                res.append(word2.charAt(ptr2++));
            }
        }

        while (ptr1 < word1.length()) {
            res.append(word1.charAt(ptr1++));
        }

        while (ptr2 < word2.length()) {
            res.append(word2.charAt(ptr2++));
        }

        return res.toString();
    }
}
