/**
 * 3894. Traffic Signal Color
 * Difficulty: Easy | Tags: Math, String, Simulation
 * https://leetcode.com/problems/traffic-signal-color/
 *
 * Pattern: Direct Conditional Branching (Fixed Range Checks)
 *
 * Key insight: Every timer value maps to one of four fixed outcomes via disjoint comparisons, so
 * the color is decided by a constant chain of checks with no iteration or data structure.
 *
 * Time Complexity: O(1) - A fixed number of constant-time comparisons
 *
 * Space Complexity: O(1) - Returns a constant string literal with no auxiliary storage
 *
 * Edge Cases Handled: timer = 0 (Green), timer = 30 (Orange boundary, not Red), timer = 90 (Red
 * upper bound), 1..29 / negative / > 90 (Invalid); strict > 30 keeps 30 out of Red
 */
class TrafficSignalColor {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
}
