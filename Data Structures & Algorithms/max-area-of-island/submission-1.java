class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 1){
                    int area = dfs(grid,i,j);
                    maxArea = Math.max(area, maxArea);
                }
            }
        }
        return maxArea;
    }

    static int dfs(int[][] grid, int row, int col){
    //boundary conditions
        if(row<0 || row>=grid.length||
        col<0 || col>=grid[0].length||
        grid[row][col] == 0){
            return 0;
        }
    //mark visited
    grid[row][col] = 0;
    int currArea = 1;
    //traverse
    currArea+=dfs(grid, row-1, col);
    currArea+=dfs(grid, row+1, col);
    currArea+=dfs(grid, row, col-1);
    currArea+=dfs(grid, row, col+1);
    return currArea;
    }
}
