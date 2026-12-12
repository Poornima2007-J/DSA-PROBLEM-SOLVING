class Solution {
    private static final int[] dr = {1, 0, 0, -1};
    private static final int[] dc = {0, -1, 1, 0};

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (backtrack(board, i, j, word, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean backtrack(char[][] board, int r, int c, String word, int idx) {
        // if all words are matched
        if (idx == word.length()) {
            return true;
        }

        // Boundary check + Character match check
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(idx)) {
            return false;
        }

        // 1. Mark visited (in-place)
        char temp = board[r][c];
        board[r][c] = '#';

        // search in 4 directions
        for (int i = 0; i < 4; i++) {
            int nextR = r + dr[i];
            int nextC = c + dc[i];

            if (backtrack(board, nextR, nextC, word, idx + 1)) {
                return true;
            }
        }

        // 3. Backtrack: Pazhaya character-a thirumba vai
        board[r][c] = temp;
        return false;
    }
}