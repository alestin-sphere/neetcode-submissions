/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        final var copyByOld = new HashMap<Node, Node>();
        copyByOld.put(null, null);

        var curr = head;

        while (curr != null) {
            var val = curr.val;
            var next = curr.next;
            var rand = curr.random;

            var copy = copyByOld.computeIfAbsent(curr, n -> new Node(n.val));
            copy.next = copyByOld.computeIfAbsent(next, n -> n == null ? null : new Node(n.val));
            copy.random = copyByOld.computeIfAbsent(rand, n -> n == null ? null : new Node(n.val));

            curr = next;
        }

        return copyByOld.get(head);
    }
}
