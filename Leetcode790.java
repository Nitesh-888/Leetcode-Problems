public class Leetcode790 {
    //top down approach
    static int[] arr;
    public static int helper(int n){
        if(arr[n]!=0) return arr[n];
        if(n==1 || n==0) return 1;
        if(n==2) return 2;
        if(n==3) return 5;
        return arr[n]=(int)((2L*helper(n-1)+helper(n-3))%(1000000000+7));
    }
    public static int numTilings(int n) {
        arr=new int[n+1];
        return helper(n);
    }

    //bottom up approach
    public static int numTilings1(int n) {
        if(n==0 || n==1) return 1;
        if(n==2) return 2;
        int[] memo=new int[n+1];
        memo[0]=1;
        memo[1]=1;
        memo[2]=2;
        for(int i=3; i<=n; i++){
            memo[i]=(int)((2L*memo[i-1]+memo[i-3])%1000000007);
        }
        return memo[n];
    }
    public static void main(String[] args) {
        System.out.println(numTilings1(30));
    }
}
