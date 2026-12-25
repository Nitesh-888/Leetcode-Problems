package Backtracking;

class Leetcode52 {
    static int count=0;
    public static boolean isSafe(boolean[][] board, int i, int j){
        int n=board.length;

        //vertically up
        for(int row=0; row<i; row++){
            if(board[row][j]) return false;
        }

        //diagonally left
        for(int row=i-1, col=j-1; row>=0 && col>=0; row--, col--){
            if(board[row][col]) return false;
        }

        //diagonally right
        for(int row=i-1, col=j+1; row>=0 && col<n; row--, col++){
            if(board[row][col]) return false;
        }

        return true;
    }
    public static void nQueensHelper(boolean[][] board, int row){
        if(row==board.length){
            count++;
            return;
        }
        for(int col=0; col<board.length; col++){
            if(isSafe(board, row, col)){
                board[row][col]=true;
                nQueensHelper(board, row+1);
                board[row][col]=false;
            }
        }
    }
    public static void nQueens(int n){
        boolean[][] board=new boolean[n][n];
        nQueensHelper(board, 0);

    }
    public static void main(String[] args) {
        nQueens(4);   
    }
}
