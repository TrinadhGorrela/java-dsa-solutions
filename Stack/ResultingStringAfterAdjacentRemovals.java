/**
 * 3561. Resulting String After Adjacent Removals
 * Difficulty: Medium | Tags: String, Stack, Simulation
 * https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 *
 * Pattern: Stack (Adjacent Matching Simulation)
 *
 * Key insight: A stack models cancellable neighbors: scan left to right and pop
 * when the current char is alphabet-adjacent to the top (difference of 1, or 25
 * for 'a'-'z' wrap). Because each character is pushed and popped at most once,
 * this greedy local cancellation produces the final reduced string in linear
 * time.
 *
 * Time Complexity: O(N) - Each character is pushed and popped from the stack at
 * most once.
 *
 * Space Complexity: O(N) - Stack and output builder can hold up to all
 * characters in the worst case.
 *
 * Edge Cases Handled: Single-character input, wrap-around adjacency ('a' and
 * 'z'), full cancellation to empty string, no-removal case; assumes non-empty
 * input (accesses charAt(0))
 */
class ResultingStringAfterAdjacentRemovals {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        stack.push(s.charAt(0));

        for (int i = 1; i < s.length(); i++) {
            if (!stack.isEmpty() && (Math.abs(s.charAt(i) - stack.peek()) == 1
                    || Math.abs(s.charAt(i) - stack.peek()) == 25)) {
                stack.pop();
            } else {
                stack.push(s.charAt(i));
            }
        }

        StringBuilder res = new StringBuilder();
        while (!stack.isEmpty()) {
            res.append(stack.pop());
        }

        return res.reverse().toString();
    }
}
