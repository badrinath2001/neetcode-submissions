class Solution {
    public boolean isValidSudoku(char[][] board) {
        //row
        for(int i=0;i<9;i++){
        HashSet<Character> rowmap = new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[i][j] == '.'){
                continue;
                }
                if(rowmap.contains(board[i][j])){
                return false;
                }
                rowmap.add(board[i][j]);
            }
        }
        //column
        for(int i=0;i<9;i++){
        HashSet<Character> colmap = new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[j][i] == '.'){
                continue;
            }
                if(colmap.contains(board[j][i])){
                return false;
            }
                colmap.add(board[j][i]);
            }
        }
        //each box
        for(int row=0;row<9;row+=3){
            for(int col=0;col<9;col+=3){
            HashSet<Character> boxmap = new HashSet<>();
            for(int i=row;i<3 +row;i++){
                for(int j=col;j< 3 + col;j++){
                if(board[i][j] == '.'){
                continue;
                }
                if(boxmap.contains(board[i][j])){
                return false;
                }
                boxmap.add(board[i][j]);
                }
            }

            }
        }
        return true;

    }
}
