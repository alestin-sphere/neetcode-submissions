class Node {
    public boolean lastLetter;
    public Node[] children;

    public Node() {
        this.lastLetter = false;
        this.children = new Node[26];
    }
}

class WordDictionary {
    private Node root;

    public WordDictionary() {
        this.root = new Node();
    }

    public void addWord(String word) {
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
        // TODO: know how to do both the recursive and iterative patterns
        word = word.toLowerCase();
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int k, Node root) {
        var curr = root;

        for (int i = k; i < word.length(); i++) {
            var letter = word.charAt(i);

            if (letter == '.') {
                for (var child : curr.children) {
                    if (child != null && dfs(word, i + 1, child)) {
                        return true;
                    }
                }

                return false;
            } else {
                if (curr.children[letter - 'a'] == null) {
                    return false;
                }

                curr = curr.children[letter - 'a'];
            }
        }

        return curr.lastLetter;
    }
}
