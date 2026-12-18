/**
 * 129. Sum Root to Leaf Numbers
 * Difficulty: Medium | Tags: Tree, Depth-First Search, Binary Tree
 * https://leetcode.com/problems/sum-root-to-leaf-numbers/
 *
 * Pattern: Tree DFS (Preorder) with Running Path-Number Accumulation
 *
 * Key insight: A root-to-leaf path spells a decimal number, and appending a digit is prefix * 10 +
 * digit. Carrying that prefix down the DFS lets each path be formed in one visit and added to the
 * total exactly at the leaf.
 *
 * Time Complexity: O(N) - Each of the N nodes is visited once by the DFS.
 *
 * Space Complexity: O(H) - Recursion depth equals tree height H (up to N for a skewed tree, O(log
 * N) when balanced).
 *
 * Edge Cases Handled: null root (returns 0), single-node tree, one-child branches, leaf paths
 * ending in zero, zero-valued intermediate digits; the int accumulation assumes constraint-bounded
 * depth (no explicit overflow guard).
 */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class SumRootToLeafNumbers {
    int totalSum = 0;

    public int sumNumbers(TreeNode root) {
        if (root == null) {
            return 0;
        }

        totalSum = 0;
        dfs(root, root.val);

        return totalSum;
    }

    private void dfs(TreeNode node, int pathNumber) {
        if (node == null) {
            return;
        }

        if (node.left == null && node.right == null) {
            totalSum += pathNumber;
        }

        if (node.left != null) {
            dfs(node.left, pathNumber * 10 + node.left.val);
        }

        if (node.right != null) {
            dfs(node.right, pathNumber * 10 + node.right.val);
        }
    }
}
