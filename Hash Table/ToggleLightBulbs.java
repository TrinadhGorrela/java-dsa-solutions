/**
 * 3842. Toggle Light Bulbs
 * Difficulty: Easy | Tags: Array, Hash Table, Sorting, Simulation
 * https://leetcode.com/problems/toggle-light-bulbs/
 *
 * Pattern: Frequency Counting with Sorted Map (TreeMap)
 *
 * Key insight: Each toggle flips a bulb, so a bulb is on exactly when its index occurs an odd
 * number of times; counting frequencies and keeping odd keys yields the answer. Iterating the
 * TreeMap's keys delivers the result in ascending order for free.
 *
 * Time Complexity: O(N log M) - N insertions into a TreeMap of M distinct bulb indices
 *
 * Space Complexity: O(M) - TreeMap of distinct indices plus the output list of on bulbs
 *
 * Edge Cases Handled: empty list, single element, paired duplicate toggles that cancel (even
 * frequency), zero or negative bulb indices, unsorted or already-sorted input; null input or null
 * elements are not handled (NPE)
 */
class ToggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> freq = new TreeMap<>();
        List<Integer> onBulb = new ArrayList<>();

        for (int i = 0; i < bulbs.size(); i++) {
            freq.put(bulbs.get(i), freq.getOrDefault(bulbs.get(i), 0) + 1);
        }

        for (int bulb : freq.keySet()) {
            if (freq.get(bulb) % 2 != 0) {
                onBulb.add(bulb);
            }
        }

        return onBulb;
    }
}
