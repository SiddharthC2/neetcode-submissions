class Solution {
    public boolean isValidSudoku(char[][] board) {
        return isValidRows(board) && isValidCols(board) && isValidBlocks(board);
    }

    private boolean isValidRows(final char[][] board) {
        boolean[] isPresent;
        for (int i=0; i<9; i++) {
            isPresent = new boolean[9];
            for (int j=0; j<9; j++) {
                if (board[i][j] == '.') continue;
                if (isPresent[board[i][j]-'0'-1]) {
                    return false;
                }
                else {
                    isPresent[board[i][j]-'0'-1] = true;
                }
            }
        }
        return true;
    }

    private boolean isValidCols(final char[][] board) {
        boolean[] isPresent;
        for (int i=0; i<9; i++) {
            isPresent = new boolean[9];
            for (int j=0; j<9; j++) {
                if (board[j][i] == '.') continue;
                if (isPresent[board[j][i]-'0'-1]) {
                    return false;
                }
                else {
                    isPresent[board[j][i]-'0'-1] = true;
                }
            }
        }
        return true;
    }

    private boolean isValidBlocks(final char[][] board) {
        boolean[] isPresent;
        for (int i=0; i<9; i++) {
            isPresent = new boolean[9];
            int row0 = (i/3)*3, col0 = (i%3)*3;
            int row3 = row0+3, col3 = col0+3;
            for (int row=row0; row<row3; row++) {
                for (int col=col0; col<col3; col++) {
                    if (board[row][col] == '.') continue;
                    if (isPresent[board[row][col]-'0'-1]) {
                        return false;
                    }
                    else {
                        isPresent[board[row][col]-'0'-1] = true;
                    }
                }
            }
        }
        return true;
    }
}
