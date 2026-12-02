/**
 * 1202. Smallest String With Swaps
 * Difficulty: Medium | Tags: Array, Hash Table, String, Depth-First Search,
 * Breadth-First Search, Union-Find, Sorting
 * https://leetcode.com/problems/smallest-string-with-swaps/
 *
 * Pattern: Graph Connectivity via DFS (Connected Components) + Sorting
 *
 * Key insight: Transitive swaps make every character in a connected component
 * freely permutable among its indices. Sorting a component's characters and
 * assigning them to its indices in ascending order therefore yields the
 * lexicographically smallest reachable string.
 *
 * Time Complexity: O(N log N + P) - Builds the adjacency list in O(N + P),
 * visits each vertex and edge once with DFS, and sorting all components costs
 * at most O(N log N) in total (N = s.length(), P = pairs.size()).
 *
 * Space Complexity: O(N + P) - The adjacency list stores 2P directed entries,
 * while the visited flags, result buffer, per-component lists, and DFS
 * recursion stack scale with N.
 *
 * Edge Cases Handled: empty string with no pairs (returns ""), single
 * character, no swaps / fully disconnected graph, duplicate pairs and
 * self-loops (visited guard prevents revisits), already-smallest or
 * all-same-character strings; negative or out-of-range pair indices are not
 * validated and would throw an exception.
 */
class SmallestStringWithSwaps {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[s.length()];
        char[] result = new char[s.length()];

        for (int i = 0; i < s.length(); i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            adj.get(pair.get(0)).add(pair.get(1));
            adj.get(pair.get(1)).add(pair.get(0));
        }

        for (int i = 0; i < visited.length; i++) {
            if (!visited[i]) {
                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(adj, indices, chars, visited, s, i);

                Collections.sort(indices);
                Collections.sort(chars);

                for (int j = 0; j < indices.size(); j++) {
                    result[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(result);
    }

    private void dfs(List<List<Integer>> adj, List<Integer> indices, List<Character> chars, boolean[] visited, String s,
            int curr) {
        visited[curr] = true;
        indices.add(curr);
        chars.add(s.charAt(curr));

        for (int neighbor : adj.get(curr)) {
            if (!visited[neighbor]) {
                dfs(adj, indices, chars, visited, s, neighbor);
            }
        }

    }
}
