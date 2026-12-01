/**
 * 1201. Ugly Number III
 * Difficulty: Medium | Tags: Math, Binary Search, Combinatorics, Number Theory,
 * Least Common Multiple, Euclidean Algorithm, Greatest Common Divisor,
 * Inclusion-Exclusion Principle
 * https://leetcode.com/problems/ugly-number-iii/
 *
 * Pattern: Binary Search on Answer + Inclusion-Exclusion Principle (LCM/GCD)
 *
 * Key insight: The count of numbers <= x divisible by a, b, or c follows
 * inclusion-exclusion over pairwise and triple LCMs, and this count is
 * monotonic in x. Binary searching for the smallest x with count >= n gives the
 * nth ugly number.
 *
 * Time Complexity: O(log R * log M) - Binary search over range R = 2e9 with
 * constant GCD/LCM computations per check (M = max(a,b,c))
 *
 * Space Complexity: O(1) - Only scalar variables for bounds, counts, and GCD
 *
 * Edge Cases Handled: Overlapping divisors among a, b, c handled by
 * inclusion-exclusion; LCM computed as (x/gcd)*y to reduce overflow risk; long
 * arithmetic used for counts, LCMs, and search bounds
 */
class UglyNumberIII {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1;
        long right = 2_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            long count = (mid / a) + (mid / b) + (mid / c) - (mid / lcm(a, b))
                    - (mid / lcm(b, c)) - (mid / lcm(a, c)) + (mid / lcm(lcm(a, b), c));

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long lcm(long t, long s) {
        long origT = t;
        long origS = s;

        while (t != 0) {
            long temp = t;
            t = s % t;
            s = temp;
        }

        return (origT / s) * origS;
    }
}
