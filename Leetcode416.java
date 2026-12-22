
public class Leetcode416 {
    public static boolean helper(int[] nums, int tar, int i, Boolean[][] memo){
        if(tar==0){
            return true;
        }
        if(i==nums.length || tar<0) {
            return false;
        }
        if(memo[tar][i]!=null) return memo[tar][i];
        boolean skip=helper(nums, tar, i+1, memo);
        boolean takes=helper(nums, tar-nums[i], i+1, memo);
        return memo[tar][i]=(skip || takes);
    }
    public static  boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int num : nums){
            sum+=num;
        }
        if(sum%2!=0) return false;
        int tar=sum/2;
        Boolean[][] memo=new Boolean[tar+1][n];
        return helper(nums, tar, 0, memo);
    }
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 5};
        System.out.println(canPartition(nums));
    }
}
