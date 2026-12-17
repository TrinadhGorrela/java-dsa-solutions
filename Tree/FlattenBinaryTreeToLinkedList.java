/**
 * 114. Flatten Binary Tree to Linked List
 * Difficulty: Medium | Tags: Linked List, Stack, Tree, Depth-First Search, Binary Tree
 * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 *
 * Pattern: Recursive In-Place Relinking (Preorder Left-Tail Splicing)
 *
 * Key insight: To flatten in preorder without extra storage, splice the left subtree between the
 * root and right subtree by attaching root.right to the left subtree's rightmost node, then move
 * left to root.right; repeating down the right spine preserves preorder order.
 *
 * Time Complexity: O(N) - Each node is visited a constant number of times across flattening and
 * rightmost-tail searches.
 *
 * Space Complexity: O(H) - Recursion stack for flatten/findRightmost, where H is tree height (O(N)
 * skewed, O(log N) balanced).
 *
 * Edge Cases Handled: null root (no-op), single node, left-skewed and right-skewed trees, nodes
 * with both left and right children, already right-skewed (already flattened) tree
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
class FlattenBinaryTreeToLinkedList {
    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }

        TreeNode leftSubtree = root.left;
        TreeNode rightSubtree = root.right;

        if (leftSubtree != null) {
            TreeNode leftTail = findRightmost(leftSubtree);
            leftTail.right = rightSubtree;
            root.right = leftSubtree;
            root.left = null;
        }

        flatten(root.right);
    }

    private TreeNode findRightmost(TreeNode node) {
        if (node.right == null) {
            return node;
        }

        return findRightmost(node.right);
    }
}
