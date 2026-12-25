package Backtracking;
import java.util.ArrayList;
import java.util.List;

class Leetcode51 {
    public static boolean isSafe(ArrayList<String> board, int i, int j){
        int n=board.size();

        //vertically up
        for(int row=0; row<i; row++){
            if(board.get(row).charAt(j)=='Q') return false;
        }

        //diagonally left
        for(int row=i-1, col=j-1; row>=0 && col>=0; row--, col--){
            if(board.get(row).charAt(col)=='Q') return false;
        }

        //diagonally right
        for(int row=i-1, col=j+1; row>=0 && col<n; row--, col++){
            if(board.get(row).charAt(col)=='Q') return false;
        }

        return true;
    }
    public static void nQueensHelper(List<List<String>> ans, int row, ArrayList<String> board){
        if(row==board.size()){
            ans.add(new ArrayList<>(board));
            return;
        }
        for(int col=0; col<board.size(); col++){
            if(isSafe(board, row, col)){
                StringBuilder sbRec=new StringBuilder(board.get(row));
                sbRec.setCharAt(col, 'Q');
                board.set(row, sbRec.toString());

                nQueensHelper(ans, row+1, board);
        
                StringBuilder sbBac=new StringBuilder(board.get(row));
                sbBac.setCharAt(col, '.');
                board.set(row, sbBac.toString());

            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        StringBuilder row = new StringBuilder();
        for(int i=0; i<n; i++){
            row.append('.');
        }

        ArrayList<String> board = new ArrayList<>();
        for(int i=0; i<n; i++){
            board.add(row.toString());
        }
        nQueensHelper(ans, 0, board);
        return ans;

    }
    public static void main(String[] args) {
        
    }
}
