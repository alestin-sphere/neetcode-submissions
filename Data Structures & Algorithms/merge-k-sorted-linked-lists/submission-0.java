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
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }

        // Divide and Conquer loop
        while (lists.length > 1) {
            var mergedLists = new ArrayList<ListNode>();

            // Merge pairs of lists (or individual for odd one out)
            for (int i = 0; i < lists.length; i += 2) {
                var l1 = lists[i];
                var l2 = i + 1 < lists.length ? lists[i + 1] : null;

                mergedLists.add(mergeLists(l1, l2));
            }

            // Reset the list with the newly merged lists
            // (the arg is essentially a type cast)
            lists = mergedLists.toArray(ListNode[]::new);
        }

        return lists[0];
    }

    private ListNode mergeLists(ListNode l1, ListNode l2) {
        final var dummy = new ListNode();
        var tail = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }

            tail = tail.next;
        }

        tail.next = l1 != null ? l1 : l2;

        return dummy.next;
    }
}
