/**
 * 3983. Subsequence After One Replacement
 * Difficulty: Medium | Tags: Two Pointers, String
 * https://leetcode.com/problems/subsequence-after-one-replacement/
 *
 * Pattern: Prefix-Suffix Greedy Matching (Two Pointers)
 *
 * Key insight: Precompute the earliest greedy match index in t for each prefix
 * of s (left-to-right) and the latest greedy match index for each suffix of s
 * (right-to-left). Replacing s[i] is valid iff there is a gap of at least one
 * position in t between prefix[i-1] and suffix[i+1]; greedy boundary matching
 * maximizes this gap, so checking it is sufficient.
 *
 * Time Complexity: O(|s| + |t|) - Each pointer (i and j) moves monotonically
 * across its string in both passes.
 *
 * Space Complexity: O(|s|) - Two auxiliary arrays (prefix/suffix) of length
 * |s|.
 *
 * Edge Cases Handled: s longer than t (immediate false), replacement at
 * first/last index (sentinel bounds), no valid alignment for any index (returns
 * false), single-character strings; assumes non-null inputs per problem
 * constraints.
 */
class SubsequenceAfterOneReplacement {
    public boolean canMakeSubsequence(String s, String t) {
        if (s.length() > t.length()) {
            return false;
        }

        int[] prefix = new int[s.length()];
        int[] suffix = new int[s.length()];
        int j = 0;

        for (int i = 0; i < s.length(); i++) {
            while (j < t.length() && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            prefix[i] = j;

            if (j != t.length()) {
                j++;
            }
        }

        j = t.length() - 1;

        for (int i = s.length() - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            suffix[i] = j;

            if (j != -1) {
                j--;
            }
        }

        for (int i = 0; i < s.length(); i++) {
            int left = i == 0 ? -1 : prefix[i - 1];
            int right = i == s.length() - 1 ? t.length() : suffix[i + 1];

            if (right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}
