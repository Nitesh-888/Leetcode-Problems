import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Leetcode18 {
    //like 3sum approach
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0; i<n; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j=i+1; j<n; j++){
                if(j>i+1 && nums[j]==nums[j-1]) continue;
                int st=j+1, end=n-1;
                long tar=(long)target-nums[i]-nums[j];
                while(st<end){
                    int sum=nums[st]+nums[end];
                    if(sum==tar){
                        ArrayList<Integer> quadruplet=new ArrayList<>();
                        quadruplet.add(nums[i]);
                        quadruplet.add(nums[j]);
                        quadruplet.add(nums[st]);
                        quadruplet.add(nums[end]);
                        ans.add(quadruplet);
                        st++;
                        end--;
                        while (st<end && nums[st]==nums[st-1]) st++;
                        while (st<end && nums[end]==nums[end+1]) end--;
                    }else if(sum>tar){
                        end--;
                    }else{
                        st++;
                    }
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
