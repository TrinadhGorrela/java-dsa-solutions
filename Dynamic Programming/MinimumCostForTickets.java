/**
 * 983. Minimum Cost For Tickets
 * Difficulty: Medium | Tags: Array, Dynamic Programming
 * https://leetcode.com/problems/minimum-cost-for-tickets/
 *
 * Pattern: Dynamic Programming (1D Bottom-Up over Calendar Days)
 *
 * Key insight: On any non-travel day the optimal cost is identical to the
 * previous day, so only travel days need a decision; for a travel day we take
 * the cheapest of a 1-day, 7-day, or 30-day pass ending here. Since each pass
 * reaches back a fixed number of days, `max(0, day - k)` lets passes cover the
 * start of the calendar without a separate base case.
 *
 * Time Complexity: O(D) - Iterates every calendar day from 1 to the last travel
 * day, where D is `days[days.length - 1]`; work per day is constant.
 *
 * Space Complexity: O(D) - Two arrays of size `lastDay + 1` (the DP table and
 * the travel-day lookup) scale with the last travel day.
 *
 * Edge Cases Handled: single travel day; consecutive travel days; large gaps
 * with no travel; a pass extending past the first day (clamped via `Math.max(0,
 * day - k)`); a pass longer than the whole span; assumes `days` is non-empty
 * and sorted ascending (empty input would throw on `days[days.length - 1]`);
 * safe for non-negative day values.
 */
class MinimumCostForTickets {
    public int mincostTickets(int[] days, int[] costs) {
        int lastDay = days[days.length - 1];
        int[] dp = new int[lastDay + 1];
        boolean[] isTravelDay = new boolean[lastDay + 1];

        for (int day : days) {
            isTravelDay[day] = true;
        }

        for (int day = 1; day < dp.length; day++) {
            if (!isTravelDay[day]) {
                dp[day] = dp[day - 1];
            } else {
                int oneDay = dp[day - 1] + costs[0];
                int sevenDay = dp[Math.max(0, day - 7)] + costs[1];
                int thirtyDay = dp[Math.max(0, day - 30)] + costs[2];

                dp[day] = Math.min(oneDay, Math.min(sevenDay, thirtyDay));
            }
        }

        return dp[lastDay];
    }
}
