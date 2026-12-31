/**
 * 1781. Sum of Beauty of All Substrings
 * Difficulty: Medium | Tags: Hash Table, String, Counting
 * https://leetcode.com/problems/sum-of-beauty-of-all-substrings/
 *
 * Pattern: Brute-Force Substring Enumeration with Fixed-Size Frequency Counting
 *
 * Key insight: A substring's beauty is the gap between its largest and smallest nonzero character
 * frequencies. Fixing the start and extending the end updates one bucket per step, so a fixed
 * 26-slot histogram yields max/min in O(26).
 *
 * Time Complexity: O(N^2) - O(N^2) substrings, each requiring a constant 26-bucket scan to find max
 * and min
 *
 * Space Complexity: O(1) - A fixed 26-element frequency array and scalar counters
 *
 * Edge Cases Handled: Empty input and single-character strings (beauty 0), all-identical characters
 * (max == min, zero contribution); assumes non-null lowercase 'a'-'z' input (else index out of
 * bounds) and relies on the int sum not overflowing
 */
class SumOfBeautyOfAllSubstrings {
    public int beautySum(String s) {
        int totalBeauty = 0;

        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26];
            int max = 0;

            for (int j = i; j < s.length(); j++) {
                int min = Integer.MAX_VALUE;

                int in = s.charAt(j) - 'a';
                freq[in]++;

                for (int count : freq) {
                    if (count != 0) {
                        max = Math.max(max, count);
                        min = Math.min(min, count);
                    }
                }

                totalBeauty += max - min;
            }
        }

        return totalBeauty;
    }
}
