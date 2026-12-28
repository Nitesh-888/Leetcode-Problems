public class Leetcode883 {
    public int projectionArea(int[][] grid) {
        int n=grid.length;
        int count0=0;
        int rowMaxSum=0;
        int colMaxSum=0;
        for(int i=0; i<n; i++){
            int rowMax=0;
            int colMax=0;
            for(int j=0; j<n; j++){
                int curr=grid[i][j];
                if(curr==0) {
                    count0++;
                }
                rowMax=Math.max(rowMax, curr);
                colMax=Math.max(colMax, grid[j][i]);
            }
            rowMaxSum+=rowMax;
            colMaxSum+=colMax;
        } 
        return n*n-count0+rowMaxSum+colMaxSum;  
    }
}
