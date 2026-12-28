public class Leetcode598 {
    // bruete force gives Memory Limit Exceeded
    public int maxCount(int m, int n, int[][] ops) {
        int[][] mat=new int[m][n];
        for(int i=0; i<ops.length; i++){
            int a=ops[i][0];
            int b=ops[i][1];
            for(int j=0; j<a; j++){
                for(int k=0; k<b; k++){
                    mat[j][k]++;
                }
            }
        }
        int max=Integer.MIN_VALUE;
        int count=0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(mat[i][j]>max){
                    max=mat[i][j];
                    count=1;
                }else if(mat[i][j]==max){
                    count++;
                }
            }
        }
        return count;
    }
    public int maxCount1(int m, int n, int[][] ops){
        int mina=m, minb=n;
        for(int i=0; i<ops.length; i++){
            mina=Math.min(mina, ops[i][0]);
            minb=Math.min(minb, ops[i][1]);
        }
        return mina*minb;
    }
}
