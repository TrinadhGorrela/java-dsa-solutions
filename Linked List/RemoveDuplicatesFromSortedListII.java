/**
 * 82. Remove Duplicates from Sorted List II
 * Difficulty: Medium | Tags: Linked List, Two Pointers
 * https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
 *
 * Pattern: Dummy Node + Single-Pass Run Skipping (Sorted Linked List)
 *
 * Key insight: Because the list is sorted, duplicate values form contiguous runs. If the current
 * node differs from the next, it is unique and can be linked to the result; if they match, skip the
 * entire run so no node with that value is retained.
 *
 * Time Complexity: O(N) - Each node is visited at most a constant number of times in one pass.
 *
 * Space Complexity: O(1) - Reuses existing nodes and allocates only one dummy node.
 *
 * Edge Cases Handled: empty/null list, single node, no duplicates, all nodes duplicated (returns
 * null), duplicate run at head, duplicate run in middle, duplicate run at tail.
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class RemoveDuplicatesFromSortedListII {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode curr = head;
        ListNode tail = new ListNode();
        ListNode dummyHead = tail;

        while (curr != null && curr.next != null) {

            if (curr.val != curr.next.val) {
                ListNode next = curr.next;
                curr.next = null;

                tail.next = curr;
                curr = next;
                tail = tail.next;
            } else {
                int val = curr.val;

                while (curr != null && curr.val == val) {
                    curr = curr.next;
                }
            }
        }

        if (curr != null) {
            tail.next = curr;
        }

        return dummyHead.next;
    }
}
