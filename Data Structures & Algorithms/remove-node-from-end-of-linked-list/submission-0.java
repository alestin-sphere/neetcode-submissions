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
        var left = dummy;
        var right = head;

        while (n > 0 && right != null) {
            right = right.next;
            n--;
        }

        while (right != null) {
            right = right.next;
            left = left.next;
        }

        // Temp n+1th node ref
        var tmp = left.next.next;

        // Delete nth node
        left.next.next = null;

        // Connect n-1th node to n+1th node
        left.next = tmp;

        return dummy.next;
    }
}
