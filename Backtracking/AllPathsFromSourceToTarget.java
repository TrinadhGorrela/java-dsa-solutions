/**
 * 797. All Paths From Source to Target
 * Difficulty: Medium | Tags: Backtracking, Depth-First Search, Breadth-First Search, Graph Theory,
 * Directed Acyclic Graph
 * https://leetcode.com/problems/all-paths-from-source-to-target/
 *
 * Pattern: Backtracking (DFS Path Enumeration)
 *
 * Key insight: Because the graph is a DAG, DFS cannot revisit nodes in a cycle, so exploring every
 * outgoing edge and undoing the choice after recursion enumerates all 0-to-(n-1) paths without a
 * separate visited-state array.
 *
 * Time Complexity: O(P * N) - P is the number of valid paths (up to 2^(N-2)); each path of length
 * up to N is copied when found.
 *
 * Space Complexity: O(N) auxiliary - Recursion stack and current path hold up to N nodes (excluding
 * the output list of all paths).
 *
 * Edge Cases Handled: single path, many branching paths, node directly connected to target, and
 * DAGs with no cycles (no visited array needed); assumes n >= 2 per constraints.
 */
class AllPathsFromSourceToTarget {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> result = new ArrayList<>();

        backtrack(result, graph, new ArrayList<>(), 0, graph.length - 1);

        return result;
    }

    private void backtrack(List<List<Integer>> result, int[][] graph, List<Integer> currentPath, int node, int target) {
        if (node == target) {
            currentPath.add(node);
            result.add(new ArrayList<>(currentPath));
            currentPath.remove(currentPath.size() - 1);
            return;
        }

        for (int neighbor : graph[node]) {
            currentPath.add(node);
            backtrack(result, graph, currentPath, neighbor, target);
            currentPath.remove(currentPath.size() - 1);
        }
    }
}
