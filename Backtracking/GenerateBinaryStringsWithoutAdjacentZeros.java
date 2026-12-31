/**
 * 3211. Generate Binary Strings Without Adjacent Zeros
 * Difficulty: Medium | Tags: String, Backtracking, Bit Manipulation
 * https://leetcode.com/problems/generate-binary-strings-without-adjacent-zeros/
 *
 * Pattern: Backtracking (DFS with Pruned Branching)
 *
 * Key insight: No "00" is the only constraint, so validity depends solely on the last character.
 * DFS appends '1' unconditionally and '0' only after '1' (or at the start), so every valid string
 * is built once and no invalid prefix is ever explored.
 *
 * Time Complexity: O(n * F(n+2)) - F(n+2) valid strings are emitted (Fibonacci growth ~ 1.618^n),
 * and each construction copies up to n chars
 *
 * Space Complexity: O(n * F(n+2)) for the returned list; O(n) auxiliary recursion stack
 *
 * Edge Cases Handled: n = 1 (returns ["0", "1"]), leading zeros, all-ones and alternating strings;
 * adjacent zeros are pruned. Assumes n >= 0 (negative n recurses with no terminating base case)
 */
class GenerateBinaryStringsWithoutAdjacentZeros {
    public List<String> validStrings(int n) {
        List<String> result = new ArrayList<>();
        generate(n, "", result);

        return result;
    }

    private void generate(int n, String curr, List<String> result) {
        if (curr.length() == n) {
            result.add(curr);
            return;
        }

        if (curr.isEmpty()) {
            generate(n, curr + '0', result);
            generate(n, curr + '1', result);
        } else {
            if (curr.charAt(curr.length() - 1) == '1') {
                generate(n, curr + '0', result);
                generate(n, curr + '1', result);
            } else {
                generate(n, curr + '1', result);
            }
        }
    }
}
