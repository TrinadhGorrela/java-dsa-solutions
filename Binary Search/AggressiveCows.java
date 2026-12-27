/**
 * 712207. Aggressive Cows
 * Difficulty: Medium | Tags: Binary Search
 * https://www.geeksforgeeks.org/problems/aggressive-cows/1
 *
 * Pattern: Binary Search on Answer + Greedy Feasibility Check
 *
 * Key insight: Feasibility is monotonic in the minimum separation - if k cows fit at distance d,
 * they also fit at any smaller distance - so binary search finds the largest feasible d. The greedy
 * check places each cow in the earliest stall respecting d, which is optimal because skipping an
 * earlier stall never allows more cows to fit.
 *
 * Time Complexity: O(N log N + N log D) - Sorting plus binary search over distance range D =
 * max(stalls) - min(stalls), with an O(N) greedy feasibility check at each step
 *
 * Space Complexity: O(log N) - Arrays.sort recursion stack; greedy check uses O(1) extra space
 *
 * Edge Cases Handled: all stalls at the same position (range 0 returns 0), k = 1 (returns full
 * range), k greater than stall count (returns 0), duplicate stall positions, overflow-safe
 * midpoint; assumes non-null input and k >= 1
 */
class AggressiveCows {
    public int aggressiveCows(int[] arr, int k) {
        Arrays.sort(arr);
        int left = 1;
        int right = arr[arr.length - 1] - arr[0];
        int bestDist = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (countCowsPlaced(arr, mid) >= k) {
                bestDist = Math.max(bestDist, mid);
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return bestDist;
    }

    private int countCowsPlaced(int[] stalls, int minDist) {
        int placed = 1;
        int lastPlaced = stalls[0];

        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - lastPlaced >= minDist) {
                lastPlaced = stalls[i];
                placed++;
            }
        }

        return placed;
    }
}
