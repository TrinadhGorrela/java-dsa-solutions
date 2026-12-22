/**
 * 3545. Minimum Deletions for At Most K Distinct Characters
 * Difficulty: Easy | Tags: Hash Table, String, Greedy, Sorting, Counting
 * https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
 *
 * Pattern: Greedy + Min-Heap (Frequency Counting)
 *
 * Key insight: Deleting a character removes all of its occurrences at once, so its cost is exactly
 * its frequency; keeping at most k distinct characters therefore means discarding the cheapest
 * (least frequent) ones first. A min-heap yields each smallest frequency in O(log D).
 *
 * Time Complexity: O(N + D log D) - Counting frequencies is O(N); inserting and polling D distinct
 * frequencies in the min-heap costs O(D log D), where N = |s| and D = distinct chars
 *
 * Space Complexity: O(D) - HashMap and min-heap hold one entry per distinct character
 *
 * Edge Cases Handled: empty string (returns 0), k >= distinct characters (no deletions), k == 0 or
 * negative k (deletes every character), single character / all-identical input, tied frequencies
 * (heap tie order does not affect the deletion count), null input not handled (s.toCharArray()
 * throws NullPointerException)
 */
class MinimumDeletionsForAtMostKDistinctCharacters {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        Queue<Integer> queue = new PriorityQueue<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (char c : freq.keySet()) {
            queue.add(freq.get(c));
        }

        int del = 0;

        while (queue.size() > k) {
            del += queue.poll();
        }

        return del;
    }
}
