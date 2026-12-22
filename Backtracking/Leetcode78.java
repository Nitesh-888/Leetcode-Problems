package Backtracking;
import java.util.ArrayList;
import java.util.List;
public class Leetcode78 {
    public void helper(int[] nums, int i, ArrayList<Integer> arr, List<List<Integer>> ans){
        if(i==nums.length){
            ans.add(new ArrayList<>(arr));
            return;
        }
        helper(nums, i+1, arr, ans);
        arr.add(nums[i]);
        helper(nums, i+1, arr, ans);
        arr.remove(arr.size()-1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        helper(nums, 0, new ArrayList<>(), ans);
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
