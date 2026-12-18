/**
 * 2300. Successful Pairs of Spells and Potions
 * Difficulty: Medium | Tags: Array, Two Pointers, Binary Search, Sorting
 * https://leetcode.com/problems/successful-pairs-of-spells-and-potions/
 *
 * Pattern: Sort + Binary Search (Lower Bound on Success Threshold)
 *
 * Key insight: After sorting potions, the ones satisfying spell * potion >= success always form a
 * suffix. Binary search finds the first index in that suffix, so the pair count is simply
 * potions.length minus that index. The product is widened to long to avoid int overflow.
 *
 * Time Complexity: O(P log P + S log P) - Sorting P potions costs O(P log P), then each of S spells
 * runs one O(log P) binary search.
 *
 * Space Complexity: O(S + log P) - Result array of size S; Arrays.sort uses O(log P) stack for
 * dual-pivot quicksort on primitives.
 *
 * Edge Cases Handled: no successful potion (count 0), all potions successful (count =
 * potions.length), duplicate potions (lower bound returns the first qualifying index),
 * single-element arrays, and large products (long cast prevents overflow); success is treated as a
 * long threshold.
 */
class SuccessfulPairsOfSpellsAndPotions {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int[] pairs = new int[spells.length];
        Arrays.sort(potions);

        for (int i = 0; i < spells.length; i++) {
            pairs[i] = potions.length - findFirstSuccessfulPotion(potions, spells[i], success);
        }

        return pairs;
    }

    private int findFirstSuccessfulPotion(int[] potions, int spell, long success) {
        int left = 0;
        int right = potions.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if ((long) spell * potions[mid] >= success) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
