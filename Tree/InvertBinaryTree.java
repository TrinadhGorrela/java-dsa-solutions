/**
 * 226. Invert Binary Tree
 * Difficulty: Easy | Tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * https://leetcode.com/problems/invert-binary-tree/
 *
 * Pattern: Depth-First Search (Recursive Subtree Swap)
 *
 * Key insight: Inverting a binary tree requires swapping every node's left and right children.
 * Applying this swap at the current node and recursing into both subtrees inverts the whole tree.
 *
 * Time Complexity: O(N) - Visits each node exactly once to perform a constant-time swap.
 *
 * Space Complexity: O(H) - Recursion stack uses height H (O(log N) balanced, O(N) skewed).
 *
 * Edge Cases Handled: null root returns null; single-node tree; unbalanced or skewed trees.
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
class InvertBinaryTree {
    public TreeNode invertTree(TreeNode root) {
        return invertSubtree(root);
    }

    private TreeNode invertSubtree(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode tempLeft = root.left;
        TreeNode tempRight = root.right;

        root.left = tempRight;
        root.right = tempLeft;

        invertSubtree(root.left);
        invertSubtree(root.right);

        return root;
    }
}
