import java.util.Arrays;

public class Leetcode16 {
    //brute force (accepted)
    public int threeSumClosest(int[] nums, int target) {
        int n=nums.length;
        int minDiff=Integer.MAX_VALUE;
        int ans=0;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                for(int k=j+1; k<n; k++){
                    int sum=nums[i]+nums[j]+nums[k];
                    int currDiff=Math.abs(sum-target);
                    if(minDiff>currDiff){
                        ans=sum;
                        minDiff=currDiff;
                    }
                }
            }
        }
        return ans;
    }
    //optimal approach (like 3 sum)
    public int threeSumClosest1(int[] nums, int target) {
        Arrays.sort(nums);
        int n=nums.length;
        int ans=0;
        int minDiff=Integer.MAX_VALUE;
        boolean isMin=false;
        for(int i=0; i<n; i++){
            int tar=target-nums[i];
            int st=i+1, end=n-1;
            while (st<end) {
                int sum=nums[st]+nums[end];
                int currDiff=Math.abs(tar-sum);
                if(currDiff<minDiff){
                    minDiff=currDiff;
                    ans=sum+nums[i];
                }
                if(sum>tar){
                    end--;
                }else if(sum<tar){
                    st++;
                }else{
                    isMin=true;
                    break;
                }
            }
            if(isMin) break;
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
