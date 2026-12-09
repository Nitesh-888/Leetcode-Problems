public class Leetcode2256 {
    public static int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefSum=new long[n];
        prefSum[0]=nums[0];
        for(int i=1; i<n; i++){
            prefSum[i]=prefSum[i-1]+nums[i];
        }
        long[] suffSum=new long[n];
        suffSum[n-1]=0;
        for(int i=n-2; i>=0; i--){
            suffSum[i]=suffSum[i+1]+nums[i+1];
        }
        long min=Integer.MAX_VALUE;
        int idx=-1;
        for(int i=0; i<n; i++){
            long avg1=prefSum[i]/(i+1);
            long avg2=(n-i-1==0)?0:suffSum[i]/(n-i-1);
            long avgDiff=Math.abs(avg1-avg2);
            if(min>avgDiff){
                min=avgDiff;
                idx=i;
            }
        }
        return idx;
    }
    public static void main(String[] args) {
        System.out.println(minimumAverageDifference(new int[]{2,5,3,9,5,3}));
    }
}
