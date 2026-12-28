import java.util.Arrays;

public class Leetcode976 {
    public int largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        for(int i=nums.length-1; i>=2; i--){
            int a=nums[i];
            int b=nums[i-1];
            int c=nums[i-2];
            if(a+b>c && b+c>a && a+c>b){
                return a+b+c;
            }
        }
        return 0;
    }
}
