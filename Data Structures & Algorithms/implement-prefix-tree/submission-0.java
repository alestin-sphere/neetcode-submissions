class Node {
    public boolean lastLetter;
    public Node[] children;

    public Node() {
        this.lastLetter = false;
        this.children = new Node[26];
    }
}

class PrefixTree {
    private Node root;

    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {
        word = word.toLowerCase();

        var curr = root;

        for (var letter : word.toCharArray()) {
            var i = letter - 'a';

            if (curr.children[i] == null) {
                curr.children[i] = new Node();
            }

            curr = curr.children[i];
        }

        curr.lastLetter = true;
    }

    public boolean search(String word) {
        word = word.toLowerCase();

        var curr = root;

        for (var letter : word.toCharArray()) {
            var i = letter - 'a';

            if (curr.children[i] == null) {
                return false;
            }

            curr = curr.children[i];
        }

        return curr.lastLetter;
    }

    public boolean startsWith(String prefix) {
        prefix = prefix.toLowerCase();

        var curr = root;

        for (var letter : prefix.toCharArray()) {
            var i = letter - 'a';

            if (curr.children[i] == null) {
                return false;
            }

            curr = curr.children[i];
        }

        return true;
    }
}
