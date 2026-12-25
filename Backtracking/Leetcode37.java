package Backtracking;

class Leetcode37 {
    public boolean isValid(char[][] board, int x, int y, int n){
        for(int i=0; i<9; i++){
            if(board[x][i]==(char)(n+'0')){
                return false;
            }
        }
        for(int i=0; i<9; i++){
            if(board[i][y]==(char)(n+'0')){
                return false;
            }
        }

        int row=(x/3)*3, col=(y/3)*3;
        for(int i=row; i<row+3; i++){
            for(int j=col; j<col+3; j++){
                if(board[i][j]==(char)(n+'0')){
                    return false;
                }
            }
        }
        return true;
    }

    public boolean solveSudokuHelper(char[][] board) {
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j]=='.'){
                    for(int k=1; k<=9; k++){
                        if(isValid(board, i, j, k)){
                            board[i][j]=(char)(k+'0');
                            if(solveSudokuHelper(board)){
                                return true;
                            }
                            board[i][j]='.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public void solveSudoku(char[][] board) {
        solveSudokuHelper(board);
    }
    public static void main(String[] args) {
        
    }
}
