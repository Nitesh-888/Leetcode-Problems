public class Leetcode2088 {
    public static int countPyramids(int[][] grid) {
        int rows=grid.length;
        int cols=grid[0].length;
        int count=0;
        //pyramidal plot
        for(int i=0; i<rows-1; i++){
            for(int j=1; j<cols-1; j++){
                if(grid[i][j]==1){
                    boolean isFound=true;
                    int currRow=i+1;
                    int st=j-1, end=j+1;
                    while(isFound){
                        for(int k=st; k<=end; k++){
                            if(grid[currRow][k]!=1){
                                isFound=false;
                                break;
                            }
                        }
                        if(isFound) {
                            count++;
                            if((currRow+1<rows) && (st-1>=0) && (end+1<cols)){
                                currRow++;
                                st--;
                                end++;
                            }else{
                                break;
                            }
                        }
                    }
                }
            }
        }
        // inverse pyramidal plot
        for(int i=rows-1; i>0; i--){
            for(int j=1; j<cols-1; j++){
                if(grid[i][j]==1){
                    boolean isFound=true;
                    int currRow=i-1;
                    int st=j-1, end=j+1;
                    while(isFound){
                        for(int k=st; k<=end; k++){
                            if(grid[currRow][k]!=1){
                                isFound=false;
                                break;
                            }
                        }
                        if(isFound) {
                            count++;
                            if((currRow-1>=0) && (st-1>=0) && (end+1<cols)){
                                currRow--;
                                st--;
                                end++;
                            }else{
                                break;
                            }
                        }
                    }
                }
            }
        }        
        return count;
    }
    public static void main(String[] args) {
        int[][] grid = new int[][]{{1, 1, 1, 1, 0}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {0, 1, 0, 0, 1}};
        System.out.println(countPyramids(grid));
    }
}
