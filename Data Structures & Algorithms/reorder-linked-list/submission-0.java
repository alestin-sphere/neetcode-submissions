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
        // Short circuit
        if (head.next == null) {
            return;
        }

        // This determines which node the slow pointer lands on
        var slow = head;
        var fast = head.next;

        // Find the middle point in the linked list
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        var second = slow.next;
        var tail = slow.next = null; // NOTE: need to detach the second half

        // Reverse the second half of the linked list
        while (second != null) {
            var next = second.next;
            second.next = tail;
            tail = second;
            second = next;
        }

        var first = head;

        // Merge both halfs in the expected order
        while (tail != null) {
            var next = head.next;
            var prev = tail.next;

            head.next = tail;
            tail.next = next;

            head = next;
            tail = prev;
        }
    }
}
