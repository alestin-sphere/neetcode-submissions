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
        ListNode dummy = new ListNode(0, head);

        var left = dummy; // this needs to be one behind otherwise it lands "on" the node to be removed
        var right = head;

        // Advance the right side n nodes ahead
        while (right != null && n > 0) {
            right = right.next;
            n--;
        }

        // Advance both sides until right reaches the end
        while (right != null) {
            right = right.next;
            left = left.next;
        }

        // Create a temp pointer to the next value after
        // the one to be removed. Clean up the removed
        // node. Then attach the next pointer to the
        // subsequent node in the list.
        var tmp = left.next.next;
        left.next.next = null;
        left.next = tmp;

        return dummy.next;
    }
}
