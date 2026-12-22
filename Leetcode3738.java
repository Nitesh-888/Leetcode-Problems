public class Leetcode3738 {
    public static int longestSubarray(int[] nums) {
        int n=nums.length;
        int prev=nums[0];
        int idx=1;
        while(idx<n){
            int curr=nums[idx];
            if(prev>curr){
                break;
            }
            prev=curr;
            idx++;
        }
        int len=idx;
        int maxSub=Math.min(len+1, n);
        for(int i=idx; i<n;){
            int st=i;
            prev=nums[i];
            i++;
            while(i<n){
                int curr=nums[i];
                if(prev>curr){
                    break;
                }
                prev=curr;
                i++;
            }
            maxSub=Math.max(maxSub, i-st+1);
            if((st>=1 && st<n-1 && nums[st-1]<=nums[st+1]) || (st>=2 && nums[st-2]<=nums[st])){
                maxSub=Math.max(maxSub, len+i-st);
            }
            len=i-st;
        }
        return maxSub;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{7,4,-10,2};
        System.out.println(longestSubarray(nums));
    }
}
