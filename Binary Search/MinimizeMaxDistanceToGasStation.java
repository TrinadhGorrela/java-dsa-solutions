/**
 * 774. Minimize Max Distance to Gas Station
 * Difficulty: Hard | Tags: Array, Binary Search
 * https://leetcode.com/problems/minimize-max-distance-to-gas-station/
 *
 * Pattern: Binary Search on Answer (Real-Valued Feasibility Check)
 *
 * Key insight: A larger target gap never requires more stations, so feasibility is monotonic and
 * binary-searchable. Splitting an existing gap of length g into pieces no wider than d takes
 * exactly ceil(g / d) - 1 new stations, so summing over all gaps tells us whether k stations
 * suffice.
 *
 * Time Complexity: O(N log(R / eps)) - Each of ~log2(R / eps) binary search steps scans all N-1
 * gaps, where R is the initial max gap and eps = 1e-6.
 *
 * Space Complexity: O(1) - Only a handful of scalar variables; no auxiliary storage.
 *
 * Edge Cases Handled: k = 0 (returns original max gap), gaps that are exact multiples of mid
 * (explicit decrement avoids off-by-one), single-element or empty stations (returns 0),
 * floating-point convergence via eps = 1e-6; assumes sorted input and int-safe gap differences (no
 * overflow guard for extreme coordinates).
 */
class MinimizeMaxDistanceToGasStation {
    public double minmaxGasDist(int[] stations, int k) {
        double low = 0;
        double high = 0;

        for (int i = 0; i < stations.length - 1; i++) {
            high = Math.max(high, stations[i + 1] - stations[i]);
        }

        double eps = 1e-6;

        while (high - low > eps) {
            double mid = low + (high - low) / 2;
            int count = countStationsNeeded(stations, mid);

            if (count > k) {
                low = mid;
            } else {
                high = mid;
            }
        }

        return high;
    }

    private int countStationsNeeded(int[] stations, double mid) {
        int count = 0;

        for (int i = 1; i < stations.length; i++) {
            int stationsInGap = (int) ((stations[i] - stations[i - 1]) / mid);

            if ((stations[i] - stations[i - 1]) == mid * stationsInGap) {
                stationsInGap--;
            }

            count += stationsInGap;
        }

        return count;
    }
}
