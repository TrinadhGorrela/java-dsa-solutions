/**
 * 326. Power of Three
 * Difficulty: Easy | Tags: Math, Recursion
 * https://leetcode.com/problems/power-of-three/
 *
 * Pattern: Repeated Division (Factor Stripping)
 *
 * Key insight: If n is a power of three, repeatedly dividing by 3 removes all factors of 3 and
 * leaves exactly 1; any other factor leaves a remainder != 1.
 *
 * Time Complexity: O(log_3 n) - n is divided by 3 on each iteration
 *
 * Space Complexity: O(1) - Only the input variable is used
 *
 * Edge Cases Handled: n <= 0 (returns false), n = 1 (3^0, returns true), non-powers of 3 (loop ends
 * with n != 1)
 */
class PowerOfThree {
    public boolean isPowerOfThree(int n) {
        if (n <= 0) {
            return false;
        }

        while (n % 3 == 0) {
            n /= 3;
        }

        return n == 1;
    }
}
