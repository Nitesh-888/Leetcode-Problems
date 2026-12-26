public class Leetcode59 {
    public int[][] generateMatrix(int n) {
        int[][] ans=new int[n][n];
        int fr=0, fc=0, lr=n-1, lc=n-1;
        for(int i=1; i<=n*n;){
            //first row
            for(int j=fc; j<=lc; j++){
                ans[fr][j]=i;
                i++;
            }
            fr++;
            //right column
            for(int j=fr; j<=lr; j++){
                ans[j][lc]=i;
                i++;
            }
            lc--;
            // bottom row
            for(int j=lc; j>=fc; j--){
                ans[lr][j]=i;
                i++;
            }
            lr--;
            //left column
            for(int j=lr; j>=fr; j--){
                ans[j][fc]=i;
                i++;
            }
            fc++;
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
