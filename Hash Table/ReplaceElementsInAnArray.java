/**
 * 2295. Replace Elements in an Array
 * Difficulty: Medium | Tags: Array, Hash Table, Simulation
 * https://leetcode.com/problems/replace-elements-in-an-array/
 *
 * Pattern: Hash Table (Value-to-Index Mapping) + Simulation
 *
 * Key insight: Store each value's current index in a HashMap, so every replace
 * operation is O(1); because values are unique, updating nums at the mapped
 * index and moving the value's entry to its new value keeps the map consistent
 * in a single pass.
 *
 * Time Complexity: O(N + M) - One pass to index N numbers, then O(1) per each
 * of the M operations
 *
 * Space Complexity: O(N) - The HashMap stores one value-to-index entry for each
 * input element
 *
 * Edge Cases Handled: single element, zero operations (returns input
 * unchanged), and repeated values never collide since inputs are unique; only
 * safe for valid operations where the replaced value exists, otherwise map.get
 * returns null and indexing would throw
 */
class ReplaceElementsInAnArray {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {
            int in = map.get(operations[i][0]);
            nums[in] = operations[i][1];
            map.remove(operations[i][0]);
            map.put(operations[i][1], in);
        }

        return nums;
    }
}
