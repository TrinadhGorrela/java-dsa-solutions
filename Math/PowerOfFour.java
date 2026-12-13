/**
 * 342. Power of Four
 * Difficulty: Easy | Tags: Math, Bit Manipulation, Recursion
 * https://leetcode.com/problems/power-of-four/
 *
 * Pattern: Repeated Division (Factor Stripping)
 *
 * Key insight: If n is a power of four, repeatedly dividing by 4 removes all factors of 4 and
 * leaves exactly 1; any other factor leaves a remainder != 1.
 *
 * Time Complexity: O(log_4 n) - n is divided by 4 on each iteration
 *
 * Space Complexity: O(1) - Only the input variable is used
 *
 * Edge Cases Handled: n <= 0 (returns false), n = 1 (4^0, returns true), non-powers of 4 (loop ends
 * with n != 1), powers of 2 that are not powers of 4 (e.g., 2, 8 leave n != 1)
 */
class PowerOfFour {
    public boolean isPowerOfFour(int n) {
        if (n <= 0) {
            return false;
        }

        while (n % 4 == 0) {
            n /= 4;
        }

        return n == 1;
    }
}
