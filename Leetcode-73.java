import java.util.ArrayList;

class Leetcode73 {
    public void helper(int[][] mat, int m, int n){
        int rows=mat.length;
        int cols=mat[0].length;
        for(int i=0; i<cols; i++){
            mat[m][i]=0;           
        }
        for(int i=0; i<rows; i++){
            mat[i][n]=0;
        }
    }
    public void setZeroes(int[][] matrix) {
        //brute force approach
        int rows=matrix.length;
        int cols=matrix[0].length;
        ArrayList<ArrayList<Integer>> zeroIdxs = new ArrayList<>();
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                ArrayList<Integer> currIdx = new ArrayList<>();
                if(matrix[i][j]==0){
                    currIdx.add(i);
                    currIdx.add(j);
                    zeroIdxs.add(currIdx);
                }
            }
        }
        for(ArrayList<Integer> list : zeroIdxs){
            helper(matrix, list.get(0), list.get(1));
        }
    }

    //optimize approach
    public static void setZeroes2(int[][] matrix){
        int rows=matrix.length;
        int cols=matrix[0].length;
        boolean[] zeroRows=new boolean[rows];
        boolean[] zeroCols=new boolean[cols];

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(matrix[i][j]==0){
                    zeroRows[i]=true;
                    zeroCols[j]=true;
                }
            }
        }
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(zeroRows[i] || zeroCols[j]){
                    matrix[i][j]=0;
                }
            }
        }
    }

    public static void setZeroes3(int[][] matrix){
        boolean row1Check=false;
        boolean col1Check=false;
        int rows=matrix.length;
        int cols=matrix[0].length;

        for(int i=0; i<cols; i++){
            if(matrix[0][i]==0){
                row1Check=true;
            }
        }
        for(int i=0; i<rows; i++){
            if(matrix[i][0]==0){
                col1Check=true;
            }
        }

        for(int i=1; i<rows; i++){
            for(int j=1; j<cols; j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
            }
        }

        for(int i=1; i<rows; i++){
            for(int j=1; j<cols; j++){
                if(matrix[i][0]==0 || matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
        }

        for(int i=0; i<cols; i++){
            if(row1Check){
                matrix[0][i]=0;
            }
        }
        for(int i=0; i<rows; i++){
            if(col1Check){
                matrix[i][0]=0;
            }
        }
    }

    public static void main(String[] args) {
        
    }
}