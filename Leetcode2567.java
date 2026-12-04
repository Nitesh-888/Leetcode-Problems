public class Leetcode2567 {
    public static int minimizeSum(int[] nums) {
        int min=Integer.MAX_VALUE;
        int nextMin=Integer.MAX_VALUE;
        int nextNextMin=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE, nextMax=Integer.MIN_VALUE, nextNextMax=Integer.MIN_VALUE;

        int n=nums.length;
        for(int i=0; i<n; i++){
            int curr=nums[i];
            if(curr<min){
                nextNextMin=nextMin;
                nextMin=min;
                min=curr;
            }else if(curr<nextMin){
                nextNextMin=nextMin;
                nextMin=curr;
            }else if(curr<nextNextMin){
                nextNextMin=curr;
            }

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
        }
        int chSmallest=Math.abs(max-nextNextMin);
        int chLargest=Math.abs(nextNextMax-min);
        int chOneEach=Math.abs(nextMax-nextMin);
        return Math.min(chSmallest, Math.min(chLargest, chOneEach));
    }
    public static void main(String[] args) {
        System.out.println(minimizeSum(new int[]{31,25,72,79,74,65}));
    }
}
