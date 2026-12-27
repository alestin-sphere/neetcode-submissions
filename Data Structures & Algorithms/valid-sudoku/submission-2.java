class Solution {
    public boolean isValidSudoku(char[][] board) {
        final var rows = new HashSet[9];
        final var cols = new HashSet[9];
        final var cell = new HashSet[9];

        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<Character>();
            cols[i] = new HashSet<Character>();
            cell[i] = new HashSet<Character>();
        }

        for (int x = 0; x < 9; x++) {
            for (int y = 0; y < 9; y++) {
                var c = board[x][y];

                if (c == '.') {
                    continue;
                }

                var b = (x / 3) * 3 + (y / 3);

                if (!rows[x].add(c) || !cols[y].add(c) || !cell[b].add(c)) {
                    return false;
                }
            }
        }

        return true;
    }
}
