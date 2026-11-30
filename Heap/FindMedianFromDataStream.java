/**
 * 295. Find Median from Data Stream
 * Difficulty: Hard | Tags: Two Pointers, Design, Sorting, Heap (Priority
 * Queue), Data Stream
 * https://leetcode.com/problems/find-median-from-data-stream/
 *
 * Pattern: Two Heaps (Max-Heap + Min-Heap)
 *
 * Key insight: Keep the lower half of the stream in a max-heap (small) and the
 * upper half in a min-heap (large), with sizes differing by at most one.
 * Because every value in small is <= every value in large, the median is
 * determined solely by the two roots, so no sorting or rescanning of the stream
 * is needed.
 *
 * Time Complexity: O(log N) per addNum (one heap insert plus a constant number
 * of rebalance moves); O(1) per findMedian (reads only heap roots); N = number
 * of inserted values
 *
 * Space Complexity: O(N) - the two heaps together hold every inserted value
 *
 * Edge Cases Handled: empty stream (findMedian returns 0), single value (large
 * is empty, so the small root is returned), odd counts (small root) and even
 * counts (roots averaged with a double cast to avoid integer division),
 * duplicates / equal boundary values (">=" routing plus rebalancing preserves
 * the ordering invariant), negative values (Integer.compare avoids subtractive
 * overflow); extremes near Integer.MAX_VALUE are not fully safe because the two
 * roots are added as ints before the cast
 */
class FindMedianFromDataStream {
    Queue<Integer> small;
    Queue<Integer> large;

    public FindMedianFromDataStream() {
        this.small = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        this.large = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (large.isEmpty() || large.peek() >= num) {
            small.add(num);
        } else {
            large.add(num);
        }

        while (large.size() > small.size()) {
            small.add(large.poll());
        }

        while (small.size() > large.size() + 1) {
            large.add(small.poll());
        }

    }

    public double findMedian() {
        if (small.isEmpty()) {
            return 0;
        }

        if (large.isEmpty() || small.size() > large.size()) {
            return small.peek();
        }

        return (double) (small.peek() + large.peek()) / 2;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
