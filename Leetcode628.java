public class Leetcode628 {
    public int maximumProduct(int[] nums) {
        int n=nums.length;
        int max=Integer.MIN_VALUE;
        int nextMax=Integer.MIN_VALUE;
        int nextNextMax=Integer.MIN_VALUE;
        int negMax=Integer.MAX_VALUE;
        int nextNeg=Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            int curr=nums[i];
            if(curr>max){
                nextNextMax=nextMax;
                nextMax=max;
                max=curr;
            }else if(curr>nextMax){
                nextNextMax=nextMax;
                nextMax=curr;
            }else if(curr>nextNextMax){
                nextNextMax=curr;
            }
            if(curr<0 && curr<negMax){
                nextNeg=negMax;
                negMax=curr;
            }else if(curr<0 && curr<nextNeg){
                nextNeg=curr;
            }
        }
        int a=max*nextMax*nextNextMax;
        int b=(negMax!=Integer.MAX_VALUE && nextNeg!=Integer.MAX_VALUE)?negMax*nextNeg*max:Integer.MIN_VALUE;
        if(a>b) return a;
        return b;
    }
}
