/**
 * 1915. Number of Wonderful Substrings
 * Difficulty: Medium | Tags: Hash Table, String, Bit Manipulation, Prefix Sum
 * https://leetcode.com/problems/number-of-wonderful-substrings/
 *
 * Pattern: Prefix Parity Bitmask + Frequency Counting (10-bit XOR mask)
 *
 * Key insight: A substring's character parities are the XOR of the parity masks of its two bounding
 * prefixes, so all-even substrings share the same mask while one-odd substrings differ in exactly
 * one bit. Counting previous prefix masks thus yields every wonderful substring in a single pass.
 *
 * Time Complexity: O(N) - Each character triggers 11 constant-time lookups (10 single-bit flips
 * plus one exact-match lookup), so time is linear in the length of word.
 *
 * Space Complexity: O(1) - The frequency table is a fixed 1024-entry (2^10) array, independent of
 * input size.
 *
 * Edge Cases Handled: Empty-prefix seed (count[0] = 1) counts substrings starting at index 0;
 * single-character and all-even substrings; long inputs with up to O(N^2) substrings counted safely
 * using long accumulators (no int overflow); empty word returns 0; only safe for lowercase 'a'..'j'
 * per constraints (10-bit mask).
 */
class NumberOfWonderfulSubstrings {
    public long wonderfulSubstrings(String word) {
        long[] count = new long[1024];
        int mask = 0;
        long result = 0;

        count[0] = 1;

        for (char c : word.toCharArray()) {
            mask ^= 1 << (c - 'a');

            for (int bitPos = 0; bitPos < 10; bitPos++) {
                result += count[mask ^ (1 << bitPos)];
            }

            result += count[mask];
            count[mask]++;
        }

        return result;
    }
}
