import java.util.ArrayList;
import java.util.List;

public class Leetcode442 {
    public List<Integer> findDuplicates(int[] nums) {
        int n=nums.length;
        List<Integer> ans=new ArrayList<>();
        for(int i=0; i<n; i++){
            int curr=Math.abs(nums[i]);
            if(nums[curr-1]<0){
                ans.add(curr);
            }else{
                nums[curr-1]=-nums[curr-1];
            }
        }
        return ans;
    }
}
