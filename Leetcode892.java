public class Leetcode892 {
    public int surfaceArea(int[][] grid) {
        int ans=0;
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++){
                int curr=grid[i][j];
                if(curr==0) continue;
                ans+=6*curr-(curr-1)*2;
                if(i-1>=0){
                    ans-=Math.min(grid[i-1][j], curr);
                }
                if(i+1<grid.length){
                    ans-=Math.min(grid[i+1][j], curr);
                }
                if(j-1>=0){
                    ans-=Math.min(grid[i][j-1], curr);
                }
                if(j+1<grid[0].length){
                    ans-=Math.min(grid[i][j+1], curr);
                }
            }
        }
        return ans;
    }

    //slightly optimized
    public int surfaceArea1(int[][] grid) {
        int ans=0;
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++){
                int curr=grid[i][j];
                if(curr==0) continue;
                ans+=6*curr-(curr-1)*2;
                if(i+1<grid.length){
                    ans-=2*Math.min(grid[i+1][j], curr);
                }
                if(j+1<grid[0].length){
                    ans-=2*Math.min(grid[i][j+1], curr);
                }
            }
        }
        return ans;
    }
}
