class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] boxes = new HashSet[9];

        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for (int x = 0; x < 9; x++) {
            for (int y = 0; y < 9; y++) {
                char c = board[x][y];
                if (c == '.') continue;

                int b = (x / 3) * 3 + (y / 3);
                
                if (!rows[x].add(c) || !cols[y].add(c) || !boxes[b].add(c)) {
                    return false;
                }
            }
        }

        return true;
    }
}
