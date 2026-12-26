import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Leetcode47 {
    List<List<Integer>> ans;
    HashSet<List<Integer>> hs;
    //brute force approach
    public void helper(int[] nums, boolean[] visited, ArrayList<Integer> arr){
        if(arr.size()==nums.length){
            if(!hs.contains(arr)){
                ArrayList<Integer> temp=new ArrayList<>(arr);
                ans.add(temp);
                hs.add(temp);
            }
            return;
        }
        for(int i=0; i<nums.length; i++){
            if(!visited[i]){
                visited[i]=true;
                arr.add(nums[i]);
                helper(nums, visited, arr);
                arr.remove(arr.size()-1);
                visited[i]=false;
            }
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        int n=nums.length;
        ans=new ArrayList<>();
        hs=new HashSet<>();
        boolean[] visited=new boolean[n];
        helper(nums, visited, new ArrayList<>());
        return ans;
    }
    //optimal approach
    /*
    Above code still generates all 8! = 40320 identical permutations and checks hs.contains(arr) every time.
    By sorting nums first and skipping duplicates in the loop, you generate each unique permutation exactly once and drop the HashSet completely.
    */
    public void helper1(int[] nums, boolean[] visited, ArrayList<Integer> arr){
        if(arr.size()==nums.length){
            ans.add(new ArrayList<>(arr));
            return;
        }
        for(int i=0; i<nums.length; i++){
            if(i>0 && nums[i]==nums[i-1] && !visited[i-1]) continue;
            if(!visited[i]){
                visited[i]=true;
                arr.add(nums[i]);
                helper1(nums, visited, arr);
                arr.remove(arr.size()-1);
                visited[i]=false;
            }
        }
    }
    public List<List<Integer>> permuteUnique1(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        ans=new ArrayList<>();
        boolean[] visited=new boolean[n];
        helper1(nums, visited, new ArrayList<>());
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
