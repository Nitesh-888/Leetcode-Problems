public class Leetcode152 {
    public static int maxProduct(int[] nums) {
        int n=nums.length;
        boolean firnegFound=false;
        int firstNegPro=1;
        int ans=Integer.MIN_VALUE;
        int prod=1;
        for(int i=0; i<n; i++){
            int curr=nums[i];
            if(curr==0){
                ans=Math.max(ans, 0);
                prod=1;
                firnegFound=false;
                continue;
            }
            prod*=curr;
            ans=Math.max(ans, prod);
            
            if(prod<0 && firnegFound) {
                ans=Math.max(ans, prod/firstNegPro);
            }
            if(curr<0){
                if(!firnegFound){
                    firstNegPro=prod;
                    firnegFound=true;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{-2,0,-1};
        System.out.println(maxProduct(nums));
    }
}
