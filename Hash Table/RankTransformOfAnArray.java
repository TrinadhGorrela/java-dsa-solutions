/**
 * 1331. Rank Transform of an Array
 * Difficulty: Easy | Tags: Array, Hash Table, Sorting
 * https://leetcode.com/problems/rank-transform-of-an-array/
 *
 * Pattern: Sorting + Hash Map (Value-to-Rank Mapping)
 *
 * Key insight: Sort a copy to determine ascending order, then assign each distinct value the next
 * rank once. Mapping original values via the hash map preserves positions while giving equal values
 * the same rank and keeping ranks consecutive.
 *
 * Time Complexity: O(N log N) - Dominated by sorting the copied array; both passes are O(N).
 *
 * Space Complexity: O(N) - Stores the sorted copy and the value-to-rank hash map.
 *
 * Edge Cases Handled: Empty array, single element, duplicates (same rank), negative values,
 * already-sorted or reverse-sorted input, all-equal values; null input not handled
 */
class RankTransformOfAnArray {
    public int[] arrayRankTransform(int[] arr) {
        Map<Integer, Integer> valueToRank = new HashMap<>();
        int[] sortedArr = Arrays.copyOf(arr, arr.length);
        int rank = 1;

        Arrays.sort(sortedArr);

        for (int i = 0; i < sortedArr.length; i++) {
            if (!valueToRank.containsKey(sortedArr[i])) {
                valueToRank.put(sortedArr[i], rank++);
            }
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = valueToRank.get(arr[i]);
        }

        return arr;
    }
}
