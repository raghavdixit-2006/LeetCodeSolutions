class Solution {
    private void helper(boolean[][] check, char[][] board, int row, int col){
        if(row < 0 ||
        row >= board.length ||
        col < 0 ||
        col >= board[0].length ||
        check[row][col] ||
        board[row][col] == 'X'){
            return;
        }
        if(board[row][col] == 'O') check[row][col] = true;

        helper(check, board, row-1, col);
        helper(check, board, row+1, col);
        helper(check, board, row, col-1);
        helper(check, board, row, col+1);
    }
    public void solve(char[][] board) {
        int row = board.length;
        int col = board[0].length;
        boolean[][] check = new boolean[row][col];
        for(int i = 0; i < col; i++){
            if(board[0][i] == 'O') helper(check, board, 0, i);
        }
        for(int i = 0; i < row; i++){
            if(board[i][0] == 'O') helper(check, board, i, 0);
        }
        for(int i = 0; i < col; i++){
            if(board[row-1][i] == 'O') helper(check, board, row-1, i);
        }
        for(int i = 0; i < row; i++){
            if(board[i][col-1] == 'O') helper(check, board, i, col-1);
        }

        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                if(!check[i][j]) board[i][j] = 'X';
            }
        }
    }
}