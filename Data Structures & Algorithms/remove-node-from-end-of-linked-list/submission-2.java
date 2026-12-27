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

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        final var dummy = new ListNode(0, head);

        // Set this one node back otherwise it
        // would land "on" the node to be removed
        var left = dummy;
        var right = head;

        // Get right pointer n ahead
        while (right != null && n > 0) {
            right = right.next;
            n--;
        }

        // Iterate to the end, left will be
        // at n-1th node (before the removal)
        while (right != null) {
            right = right.next;
            left = left.next;
        }

        // Remove the nth node (and ensure it is cleaned)
        var tmp = left.next.next;
        left.next.next = null;
        left.next = tmp;

        return dummy.next;
    }
}
