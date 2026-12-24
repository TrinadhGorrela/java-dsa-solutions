/**
 * 319. Bulb Switcher
 * Difficulty: Medium | Tags: Math, Brainteaser
 * https://leetcode.com/problems/bulb-switcher/
 *
 * Pattern: Integer Square Root by Iterative Counting (Perfect-Square Count)
 *
 * Key insight: Divisors pair up as (d, k/d), so only perfect squares have an odd number of divisors
 * and stay on; the answer is floor(sqrt(n)), counted by trial root * root <= n.
 *
 * Time Complexity: O(sqrt(N)) - Loop runs once per integer root from 1 through floor(sqrt(n))
 *
 * Space Complexity: O(1) - Only two int variables (root, onBulbs) are used
 *
 * Edge Cases Handled: n = 0 (returns 0), n = 1 (returns 1), perfect-square and non-square n; int
 * multiplication root * root overflows for n >= 46340^2, so only safe for smaller n.
 */
class BulbSwitcher {
    public int bulbSwitch(int n) {
        int root = 1;
        int onBulbs = 0;

        while (root * root <= n) {
            root++;
            onBulbs++;
        }

        return onBulbs;
    }
}
