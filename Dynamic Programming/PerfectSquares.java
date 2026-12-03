/**
 * 279. Perfect Squares
 * Difficulty: Medium | Tags: Math, Dynamic Programming, Breadth-First Search,
 * Knapsack Problem, Complete Knapsack
 * https://leetcode.com/problems/perfect-squares/
 *
 * Pattern: Complete Knapsack Dynamic Programming (Unbounded Square Sums)
 *
 * Key insight: Every optimal sum for i ends with one square s, so dp[i] = 1 +
 * min(dp[i - s]) and increasing i guarantees each remainder is already optimal.
 * The complete-knapsack view lets the same square be reused any number of
 * times.
 *
 * Time Complexity: O(N sqrt(N)) - Builds floor(sqrt(N)) squares and tries each
 * one for every value from 1 to N.
 *
 * Space Complexity: O(N) - dp array has N + 1 entries; the square list adds
 * only O(sqrt(N)).
 *
 * Edge Cases Handled: n = 0 returns 0; perfect squares including n = 1
 * short-circuit to 1; smallest non-perfect squares such as 2 and 3 use DP;
 * assumes n >= 0 within int-safe square range because negative inputs throw and
 * base * base overflows near Integer.MAX_VALUE.
 */
class PerfectSquares {
    public int numSquares(int n) {
        List<Integer> squares = new ArrayList<>();
        int base = 1;

        while (n >= base * base) {
            squares.add(base * base);
            base++;
        }

        if (squares.contains(n)) {
            return 1;
        }

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < squares.size(); j++) {
                if (i >= squares.get(j)) {
                    int rem = i - squares.get(j);

                    if (dp[rem] != Integer.MAX_VALUE) {
                        dp[i] = Math.min(dp[i], dp[rem] + 1);
                    }
                }
            }
        }

        return dp[n];
    }
}
