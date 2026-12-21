class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char ch = board[i][j];
                if (ch == '.') {
                    continue;
                }
                
                int digit = ch - '1';
                int boxId = (i / 3) * 3 + (j / 3);

                if (row[i][digit] || col[digit][j] || boxes[boxId][digit]) {
                    return false;
                }

                row[i][digit] = col[digit][j] = boxes[boxId][digit] = true;
            }
        }

        return true;
    }
}
