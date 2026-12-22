public class Leetcode3732 {
    public static long maxProduct(int[] nums) {
        int n=nums.length;
        int max=Integer.MIN_VALUE, nextMax=Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            int curr=Math.abs(nums[i]);
            if(curr>max){
                nextMax=max;
                max=curr;
            }else if(curr>nextMax){
                nextMax=curr;
            }
        }
        return (long)max * nextMax * 100000;
    }
    public static void main(String[] args) {
        System.out.println(maxProduct(new int[]{0,10,0}));
    }
}
