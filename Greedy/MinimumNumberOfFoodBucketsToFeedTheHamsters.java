/**
 * 2086. Minimum Number of Food Buckets to Feed the Hamsters
 * Difficulty: Medium | Tags: String, Dynamic Programming, Greedy
 * https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hams
 * ters/
 *
 * Pattern: Greedy (Left-to-Right Placement with Feasibility Pre-check)
 *
 * Key insight: Any hamster with no empty cell in its own or an adjacent
 * position can never be fed, so a quick feasibility pass rejects runs of
 * consecutive 'H' (including at the boundaries) with -1. Because a single
 * bucket feeds every hamster adjacent to it, placing a bucket to the right of
 * the current hamster whenever possible (falling back to the left) greedily
 * maximizes reuse, and since each cell is visited once the total work stays
 * linear.
 *
 * Time Complexity: O(N) - Two sequential linear scans of the string: one
 * feasibility check, one greedy placement pass.
 *
 * Space Complexity: O(N) - Converts the input to an auxiliary char[] so bucket
 * placements can be marked in place without mutating the caller's String.
 *
 * Edge Cases Handled: single element ('H' -> -1, '.' -> 0), empty string
 * (returns 0), consecutive 'H' pairs at the start or end, three-in-a-row 'H'
 * blocking the middle hamster (returns -1), runs requiring a bucket placed to
 * the left when the right neighbor is occupied, and all-'H' input (always -1).
 * Only safe for the '.'/'H' alphabet specified by the constraints.
 */
class MinimumNumberOfFoodBucketsToFeedTheHamsters {
    public int minimumBuckets(String hamsters) {
        if (hamsters.length() == 1) {
            return hamsters.charAt(0) == 'H' ? -1 : 0;
        }

        for (int i = 0; i < hamsters.length(); i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i == 0 && hamsters.charAt(i + 1) == 'H') {
                    return -1;
                }

                if (i == hamsters.length() - 1 && hamsters.charAt(i - 1) == 'H') {
                    return -1;
                }

                if (i > 0 && i < hamsters.length() - 1 && hamsters.charAt(i - 1) == 'H'
                        && hamsters.charAt(i + 1) == 'H') {
                    return -1;
                }
            }
        }

        char[] layout = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < layout.length; i++) {
            if (layout[i] == 'H') {
                if ((i > 0 && layout[i - 1] == 'B') || (i < layout.length - 1 && layout[i + 1] == 'B')) {
                    continue;
                }

                if (i < layout.length - 1 && layout[i + 1] == '.') {
                    layout[i + 1] = 'B';
                } else if (i > 0 && layout[i - 1] == '.') {
                    layout[i - 1] = 'B';
                }

                buckets++;
            }
        }

        return buckets;
    }
}
