import java.util.Arrays;

public class Leetcode164 {
    public int maximumGap(int[] nums) {
        int n=nums.length;
        if(n<2) return 0;
        int max=Integer.MIN_VALUE;
        Arrays.sort(nums);
        for(int i=1; i<n; i++){
            int diff=nums[i]-nums[i-1];
            max=Math.max(max, diff);
        }   
        return max;
    }
}
