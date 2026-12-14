/**
 * 1167. Minimum Cost to Connect Sticks
 * Difficulty: Medium | Tags: Array, Greedy, Heap (Priority Queue)
 * https://leetcode.com/problems/minimum-cost-to-connect-sticks/
 *
 * Pattern: Greedy + Min-Heap (Huffman-style Merge)
 *
 * Key insight: Always merge the two shortest sticks first so smaller values are propagated through
 * fewer subsequent merges. A min-heap makes extracting the two current minima efficient at each
 * step.
 *
 * Time Complexity: O(N log N) - N heap insertions plus N-1 merges, each with O(log N) heap
 * operations.
 *
 * Space Complexity: O(N) - Min-heap holds all stick lengths during processing.
 *
 * Edge Cases Handled: Single stick or empty array returns 0; duplicate lengths handled naturally;
 * assumes non-null input and total cost within 32-bit integer range.
 */
class MinimumCostToConnectSticks {
    public int connectSticks(int[] sticks) {
        Queue<Integer> queue = new PriorityQueue<>((a, b) -> Integer.compare(a, b));
        int cost = 0;

        for (int i = 0; i < sticks.length; i++) {
            queue.add(sticks[i]);
        }

        while (queue.size() >= 2) {
            int temp = queue.poll() + queue.poll();
            queue.add(temp);
            cost += temp;
        }

        return cost;
    }

    private static void runTestCase(String label, int[] sticks, int expected) {
        MinimumCostToConnectSticks solver = new MinimumCostToConnectSticks();
        int actual = solver.connectSticks(sticks);
        System.out.println(label + " -> Expected: " + expected + " | Actual: " + actual);
    }
}
