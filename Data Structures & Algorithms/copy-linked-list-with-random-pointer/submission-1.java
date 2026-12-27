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
        final var copyByNode = new HashMap<Node, Node>();
        copyByNode.put(null, null);

        var curr = head;
        
        while (curr != null) {
            var copy = copyByNode.computeIfAbsent(curr, n -> new Node(n.val));
            copy.next = copyByNode.computeIfAbsent(curr.next, n -> n == null ? null : new Node(n.val));
            copy.random = copyByNode.computeIfAbsent(curr.random, n -> n == null ? null : new Node(n.val));

            curr = curr.next;
        }

        return copyByNode.get(head);
    }
}
