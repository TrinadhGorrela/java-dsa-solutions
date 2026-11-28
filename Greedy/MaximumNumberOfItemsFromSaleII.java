/**
 * 3947. Maximum Number of Items From Sale II
 * Difficulty: Medium | Tags: Array, Greedy, Sorting, Heap (Priority Queue)
 * https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/
 *
 * Pattern: Greedy (Cheapest Profitable Coupon First) + Multiples Sieve +
 * Min-Heap
 *
 * Key insight: A coupon for value x can only be exercised on items whose value
 * is a multiple of x, so the number of discounts is the frequency over those
 * multiples minus one. A discounted purchase yields two items for price p, so
 * it beats ordinary purchases exactly when p < 2 * minPrice; taking profitable
 * coupons by increasing price is optimal because each unit of budget should buy
 * the cheapest available item first.
 *
 * Time Complexity: O(N log N + M log M) - Heap insertion/poll is O(log N) for
 * up to N candidates, and the multiples sieve visits M/1 + M/2 + ... + M/M =
 * O(M log M), where M = max(items[i][0])
 *
 * Space Complexity: O(N + M) - The heap stores at most N discounted candidates
 * and freq/coupons arrays scale with the maximum first-coordinate value M
 *
 * Edge Cases Handled: Budget below minPrice returns 0; duplicate
 * first-coordinate values are aggregated; zero-coupon and non-profitable (price
 * >= 2 * minPrice) candidates are skipped; partial affordability takes only
 * what fits the remaining budget; leftover budget falls back to minPrice; long
 * accumulation avoids intermediate overflow (final int cast assumes the result
 * fits, and empty input is only safe when budget < Integer.MAX_VALUE)
 */
class MaximumNumberOfItemsFromSaleII {
    public int maximumSaleItems(int[][] items, int budget) {
        int minPrice = Integer.MAX_VALUE;
        int size = 0;

        for (int i = 0; i < items.length; i++) {
            size = Math.max(size, items[i][0]);
            minPrice = Math.min(minPrice, items[i][1]);
        }

        int[] freq = new int[size + 1];

        for (int i = 0; i < items.length; i++) {
            freq[items[i][0]]++;
        }

        int[] coupons = new int[size + 1];

        for (int i = 1; i < coupons.length; i++) {
            if (freq[i] > 0) {
                int coupon = 0;

                for (int j = i; j < coupons.length; j += i) {
                    if (freq[j] > 0) {
                        coupon += freq[j];
                    }
                }

                coupons[i] = coupon - 1;
            }
        }

        Queue<int[]> queue = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < items.length; i++) {
            if (coupons[items[i][0]] > 0 && items[i][1] < 2L * minPrice) {
                queue.add(new int[] { items[i][1], coupons[items[i][0]] });
            }
        }

        long totalItems = 0;

        while (!queue.isEmpty() && queue.peek()[0] <= budget) {
            int[] curr = queue.poll();
            int take = Math.min(curr[1], budget / curr[0]);

            budget -= take * curr[0];
            totalItems += 2L * take;
        }

        if (budget >= minPrice) {
            totalItems += budget / minPrice;
        }

        return (int) totalItems;
    }
}
