/**
 * 8. String to Integer (atoi)
 * Difficulty: Medium | Tags: String
 * https://leetcode.com/problems/string-to-integer-atoi/
 *
 * Pattern: Linear Scan with Pre-Multiplication Overflow Check
 *
 * Key insight: Accumulate the magnitude one digit at a time and, before multiplying by 10, reject
 * digits that would exceed Integer.MAX_VALUE / 10 (or that boundary with digit > 7), clamping to
 * MAX_VALUE / MIN_VALUE without ever overflowing the int accumulator.
 *
 * Time Complexity: O(N + K^2) - One pass over the remaining characters; stripping K leading spaces
 * by repeated substring copies the tail each time (O(N^2) if all spaces).
 *
 * Space Complexity: O(N) - toCharArray() copies the remaining string into a char array.
 *
 * Edge Cases Handled: leading spaces, empty or all-space input (returns 0), '+' and '-' signs, sign
 * with no digits, trailing non-digit characters, overflow clamping to Integer.MAX_VALUE /
 * Integer.MIN_VALUE, and -2147483648; does not guard against null input.
 */
class StringToIntegerAtoi {
    public int myAtoi(String s) {
        while (s.length() > 0 && s.charAt(0) == ' ') {
            s = s.substring(1);
        }

        if (s.length() == 0) {
            return 0;
        }

        int res = 0;
        boolean isNeg = s.charAt(0) == '-' ? true : false;

        if (s.charAt(0) == '+' || s.charAt(0) == '-') {
            s = s.substring(1, s.length());
        }

        for (char c : s.toCharArray()) {
            if (c >= '0' && c <= '9') {
                if (res > Integer.MAX_VALUE / 10 || (res == Integer.MAX_VALUE / 10 && c > '7')) {
                    return isNeg ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                }

                res = res * 10 + ((int) c - '0');
            } else {
                break;
            }
        }

        if (isNeg) {
            return res * -1;
        }

        return res;
    }
}
