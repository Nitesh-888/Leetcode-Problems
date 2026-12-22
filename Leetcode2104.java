public class Leetcode2104 {
    public static long subArrayRanges(int[] nums) {
        int n=nums.length;
        long ans=0;
        for(int i=0; i<n; i++){
            int min=nums[i];
            int max=nums[i];
            for(int j=i+1; j<n; j++){
                int curr=nums[j];
                min=Math.min(min, curr);
                max=Math.max(max, curr);
                ans+=(max-min);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 3};
        System.out.println(subArrayRanges(nums));
    }
}
