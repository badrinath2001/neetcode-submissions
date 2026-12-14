class Solution {
    public int orangesRotting(int[][] grid) {

        //1. Initialise rows, columns and fresh fruits
        int gridRows = grid.length;
        int gridCols = grid[0].length;
        int fresh = 0;
        //2.Set the freshfruits count and add the rotten into the Queue to be processed
        Queue<int[]> queue = new LinkedList<>();
        for(int i =0;i<gridRows;i++){
            for(int j=0;j<gridCols;j++){
                if(grid[i][j] == 1){
                    fresh++;
                }else if(grid[i][j] == 2){
                    queue.offer(new int[]{i, j});
                }
            }
        }
    if(fresh == 0){
        return 0;
    }
        //3.Initialise time, rows & cols
        int[] dr = {-1,1,0,0};
        int[] dc = {0,0,-1,1};
        int time = 0;
        //3.Process the grid until the queue is empty 

        while(!queue.isEmpty()){

            int qsize = queue.size();
            boolean isGotRotten = false;
            for(int i=0;i<qsize;i++){

                int[] curr = queue.poll();
                int row = curr[0];
                int col = curr[1];
                // all directions
                for(int dir = 0;dir < 4; dir++){
                    int newrow = row + dr[dir];
                    int newcol = col + dc[dir];

                    if(newrow >=0 && newrow<grid.length 
                    && newcol >=0 && newcol<grid[0].length
                    && grid[newrow][newcol] == 1){
                        grid[newrow][newcol] = 2;

                        fresh--;
                        isGotRotten = true;
                        queue.offer(new int[]{newrow, newcol});
                    }
                }
            }
            if(isGotRotten){
                time++;
            }

        }

        if(fresh == 0){
            return time;
        }
        else{
            return -1;
        }

    }
}
