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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        final var dummy = new ListNode();
        var curr = dummy;
        var carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            var val1 = l1 != null ? l1.val : 0;
            var val2 = l2 != null ? l2.val : 0;

            var total = val1 + val2 + carry;
            var val = total % 10;
            carry = total / 10;

            curr.next = new ListNode(val);
            curr = curr.next;
            
            l1 = l1 != null ? l1.next : null;
            l2 = l2 != null ? l2.next : null;
        }

        return dummy.next;
    }
}
