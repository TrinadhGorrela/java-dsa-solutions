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
    // === Space-Optimized 1D Rolling Array (O(S * P + P^2) time, O(P) space) ===
    public boolean isMatch(String s, String p) {
        return spaceOptimized(s, p);
    }

    private boolean spaceOptimized(String s, String p) {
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

    // === Revision Progression (unused at runtime) ===

    // 2. Bottom-Up Tabulation (O(S * P + P^2) time, O(S * P) space)
    private boolean tabulation(String s, String p) {
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];
        dp[0][0] = true;

        for (int i = 1; i < dp.length; i++) {
            dp[i][0] = false;
        }

        for (int j = 1; j < dp[0].length; j++) {
            boolean flag = true;

            for (int k = 1; k <= j; k++) {
                if (p.charAt(k - 1) != '*') {
                    flag = false;
                    break;
                }
            }

            dp[0][j] = flag;
        }

        for (int i = 1; i < dp.length; i++) {
            for (int j = 1; j < dp[i].length; j++) {
                if (s.charAt(i - 1) == p.charAt(j - 1) || p.charAt(j - 1) == '?') {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (p.charAt(j - 1) == '*') {
                    dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
                } else {
                    dp[i][j] = false;
                }
            }
        }

        return dp[s.length()][p.length()];
    }

    // 1. Top-Down Memoization (O(S * P) time, O(S * P) space + recursion stack)
    private boolean memo(String s, String p) {
        Boolean[][] dp = new Boolean[s.length()][p.length()];

        return helper(dp, s, p, s.length() - 1, p.length() - 1);
    }

    private boolean helper(Boolean[][] dp, String s, String p, int textIndex, int patternIndex) {
        if (textIndex < 0 && patternIndex < 0) {
            return true;
        }

        if (textIndex < 0 && patternIndex >= 0) {
            for (int k = 0; k <= patternIndex; k++) {
                if (p.charAt(k) != '*') {
                    return false;
                }
            }

            return true;
        }

        if (patternIndex < 0 && textIndex >= 0) {
            return false;
        }

        if (dp[textIndex][patternIndex] != null) {
            return dp[textIndex][patternIndex];
        }

        if (s.charAt(textIndex) == p.charAt(patternIndex) || p.charAt(patternIndex) == '?') {
            return dp[textIndex][patternIndex] = helper(dp, s, p, textIndex - 1, patternIndex - 1);
        }

        if (p.charAt(patternIndex) == '*') {
            return dp[textIndex][patternIndex] = helper(dp, s, p, textIndex, patternIndex - 1)
                    || helper(dp, s, p, textIndex - 1, patternIndex);
        }

        return dp[textIndex][patternIndex] = false;
    }
}
