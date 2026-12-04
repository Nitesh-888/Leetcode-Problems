import java.util.Arrays;

public class Leetcode3041 {
    public static int binSearch(int[] nums, int st, int tar){
        int end=nums.length-1;
        int ans=-1;
        while(end>=st){
            int mid=st+(end-st)/2;
            if(nums[mid]==tar){
                ans=mid;
                end=mid-1;
            }else if(nums[mid]>tar){
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return ans;
    }
    public static int helper(int[] nums, int i, int inc, int count){
        if(i>=nums.length) return count;
        if(memo[i][inc]!=0) return memo[i][inc];
        int curr=nums[i]+inc;
        int idx1=binSearch(nums, i+1, curr);
        int idx2=binSearch(nums, i+1, curr+1);
        int max=0;
        if(idx1!=-1){
            max=helper(nums, idx1, 1, count+1);
        }
        if(idx2!=-1){
            max=Math.max(helper(nums, idx2, 0, count+1), max);
        }
        return memo[i][inc]=max+1;
    }
    static int[][] memo;
    public static int maxSelectedElements(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int max=0;
        memo=new int[n][2];
        memo[n-1][0]=0;
        memo[n-1][1]=1;
        for(int i=n-2; i>=0; i--){
            max=Math.max(max, Math.max(helper(nums, i, 0, 1), helper(nums, i, 1, 1)));
        }
        return max;
    }
    //bottom to top 
    public static int maxSelectedElements1(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int[][] memo=new int[n][2];
        int ans=0;
        for(int i=n-1; i>=0; i--){
            for(int j=0; j<2; j++){
                int curr=nums[i]+j;
                int idx1=binSearch(nums, i+1, curr);
                int idx2=binSearch(nums, i+1, curr+1);
                int max=0;
                if(idx1!=-1){
                    max=memo[idx1][1];
                }
                if(idx2!=-1){
                    max=Math.max(max, memo[idx2][0]);
                }
                memo[i][j]=max+1;
                ans=Math.max(ans, memo[i][j]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(maxSelectedElements(new int[]{12,11,8,7,2,10,18,12}));
    }
}
