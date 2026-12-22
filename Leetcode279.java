public class Leetcode279 {
    public int helper(int n, Integer[] memo){
        if(n==0) return 0;
        if(memo[n]!=null) return memo[n];
        int ans=Integer.MAX_VALUE;
        for(int i=(int)Math.sqrt(n); i>0; i--){
            int curr=helper(n-(i*i), memo)+1;
            ans=Math.min(ans, curr);
        }
        return memo[n]=ans;
    }
    public int numSquares(int n) {
        Integer[] memo=new Integer[n+1];
        memo[0]=0;
        return helper(n, memo);
    }
    public static void main(String[] args) {
        
    }
}
