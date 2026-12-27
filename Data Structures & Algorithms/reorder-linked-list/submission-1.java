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
    public void reorderList(ListNode head) {
        var slow = head;
        var fast = head.next;

        // Identify the midpoint
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        var second = slow.next; // the midpoint is next
        var tail = slow.next = null; // detach from the first half

        // Reverse the second half
        while (second != null) {
            var next = second.next;
            second.next = tail;
            tail = second;
            second = next;
        }

        var first = head;

        // Merge the halfs by interleaving
        while (tail != null) {
            var next = first.next;
            var prev = tail.next;

            first.next = tail;
            tail.next = next;

            first = next;
            tail = prev;
        }
    }
}
