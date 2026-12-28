class Solution {
    public void helper(char[][] grid, int row, int col){
        if(row >= grid.length ||
        row < 0 || 
        col >= grid[0].length ||
        col < 0 ||
        grid[row][col] == '0'){
            return;
        }
        if(grid[row][col] == '1') grid[row][col] = '0';

        helper(grid, row-1, col);
        helper(grid, row+1, col);
        helper(grid, row, col-1);
        helper(grid, row, col+1);
    }
    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int count = 0;
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                if(grid[i][j] == '1'){
                    count++;
                    helper(grid, i, j);
                }
            }
        }
        return count;
    }
}