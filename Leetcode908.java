public class Leetcode908 {
    public int smallestRangeI(int[] nums, int k) {
        int n=nums.length;
        int max=nums[0], min=nums[0];
        for(int i=1; i<n; i++){
            int curr=nums[i];
            if(curr>max) max=curr;
            if(curr<min) min=curr;
        }
        if(max-min<2*k) return 0;
        return max-min-2*k;
    }
}
