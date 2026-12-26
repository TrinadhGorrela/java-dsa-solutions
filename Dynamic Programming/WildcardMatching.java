/**
 * 44. Wildcard Matching
 * Difficulty: Hard | Tags: String, Dynamic Programming, Greedy, Recursion
 * https://leetcode.com/problems/wildcard-matching/
 *
 * Pattern: Dynamic Programming (1D Bottom-Up, Two-Row Rolling Array)
 *
 * Key insight: dp[i][j] records whether s[0..i-1] matches p[0..j-1]; every transition depends only
 * on smaller prefixes, so a rolling row suffices. A '*' either matches nothing (prev[j]) or absorbs
 * s[i-1] by extending a shorter match (curr[j - 1]).
 *
 * Time Complexity: O(S * P + P^2) - DP table fill plus O(P^2) leading-'*' prefix init
 *
 * Space Complexity: O(P) - Only the previous and current DP rows of length P + 1
 *
 * Edge Cases Handled: empty s, empty p, all-'*' pattern, leading/consecutive '*', '*' matching zero
 * characters, '?' matching any single character, no-match input; null inputs are not handled (NPE
 * on length())
 */
class WildcardMatching {
    public boolean isMatch(String s, String p) {
        boolean[] prev = new boolean[p.length() + 1];
        prev[0] = true;

        for (int j = 1; j <= p.length(); j++) {
            boolean flag = true;

            for (int k = 1; k <= j; k++) {
                if (p.charAt(k - 1) != '*') {
                    flag = false;
                    break;
                }
            }

            prev[j] = flag;
        }

        for (int i = 1; i <= s.length(); i++) {
            boolean[] curr = new boolean[p.length() + 1];

            for (int j = 1; j <= p.length(); j++) {
                if (s.charAt(i - 1) == p.charAt(j - 1) || p.charAt(j - 1) == '?') {
                    curr[j] = prev[j - 1];
                } else if (p.charAt(j - 1) == '*') {
                    curr[j] = prev[j] || curr[j - 1];
                } else {
                    curr[j] = false;
                }
            }

            prev = curr;
        }

        return prev[p.length()];
    }
}
