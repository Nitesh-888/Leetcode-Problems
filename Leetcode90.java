import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Leetcode90 {
    List<List<Integer>> ans;
    HashSet<List<Integer>> hs;
    public void helper(int[] nums, int i, ArrayList<Integer> arr){
        if(i>=nums.length){
            ArrayList<Integer> temp=new ArrayList<>(arr);
            Collections.sort(temp);
            if(!hs.contains(temp)){
                hs.add(temp);
                ans.add(temp);
            }
            return;
        }
        //skip
        helper(nums, i+1, arr);
        //take
        arr.add(nums[i]);
        helper(nums, i+1, arr);
        arr.remove(arr.size()-1);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        ans=new ArrayList<>();
        hs=new HashSet<>();
        helper(nums, 0, new ArrayList<>());
        return ans;
    }

    //optimal way
    public void helper1(int[] nums, int i, ArrayList<Integer> arr){
        if(i>=nums.length){
            ans.add(new ArrayList<>(arr));
            return;
        }
        //take
        arr.add(nums[i]);
        helper1(nums, i+1, arr);
        arr.remove(arr.size()-1);

        while (i+1<nums.length && nums[i]==nums[i+1]) i++;
        //skip
        helper1(nums, i+1, arr);
    }
    public List<List<Integer>> subsetsWithDup1(int[] nums) {
        ans=new ArrayList<>();
        Arrays.sort(nums);
        helper1(nums, 0, new ArrayList<>());
        return ans;
    }
}
