public class Leetcode343 {
    public int helper(int n, int[] memo){
        if(n==1 || n==2) return 1;
        if(memo[n]!=0) return memo[n];
        int maxProd=Integer.MIN_VALUE;
        for(int i=1; i<n; i++){
            int prod=i*Math.max(n-i, helper(n-i, memo));
            maxProd=Math.max(maxProd, prod);
        }
        return memo[n]=maxProd;
    }
    public int integerBreak(int n) {
        int[] memo=new int[n+1];
        return helper(n, memo);
    }

    //optimal approach (math trick)
    //Since 3 is the optimal factor, repeatedly subtract 3 until n <= 4, then multiply by whatever remains:
    public int integerBreak1(int n) {
        if (n == 2) return 1;
        if (n == 3) return 2;
        int product = 1;
        while (n > 4) {
            product *= 3;
            n -= 3;
        }
        return product * n;
    }
}
