import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Leetcode40 {
    //brute force approach (give TLE in last few test cases)
    List<List<Integer>> ans;
    HashSet<ArrayList<Integer>> hs;
    public void helper (int[] candi, int tar, int i, int sum, ArrayList<Integer> arr){
        if(sum>tar) return;
        if(sum==tar){
            ArrayList<Integer> temp=new ArrayList<>(arr);
            Collections.sort(temp);
            if(!hs.contains(temp)){
                ans.add(new ArrayList<>(arr));
                hs.add(temp);
            }
            return;
        }

        if(i>=candi.length){
            return;
        }
        //skip
        helper(candi, tar, i+1, sum, arr);
        //take
        arr.add(candi[i]);
        helper(candi, tar, i+1, sum+candi[i], arr);
        arr.remove(arr.size()-1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        ans=new ArrayList<>();
        hs=new HashSet<>();
        helper(candidates, target, 0, 0, new ArrayList<>());
        return ans;
    }
    
    //optimized approach
    public void helper2(int[] candi, int tar, int sum, int i, ArrayList<Integer> arr){
        if(sum>tar) return;
        if(sum==tar){
            ans.add(new ArrayList<>(arr));
            return;
        }
        if(i>=candi.length) return;
        for(int j=i; j<candi.length; j++){
            if(j>i && candi[j]==candi[j-1]) continue;
            arr.add(candi[j]);
            helper2(candi, tar, sum+candi[j], j+1, arr);
            arr.remove(arr.size()-1);
        }
    }    
    public List<List<Integer>> combinationSum2(int[] candidates, int target){
        Arrays.sort(candidates);
        ans=new ArrayList<>();
        helper2(candidates, target, 0, 0, new ArrayList<>());
        return ans;
    }


    //take & skip approach
    public void helper3(int[] candi, int tar, int sum, int i, ArrayList<Integer> arr) {
        if (sum == tar) {
            ans.add(new ArrayList<>(arr));
            return;
        }
        if (i >= candi.length || sum > tar) {
            return;
        }

        // 1. TAKE candidates[i]
        arr.add(candi[i]);
        helper(candi, tar, sum + candi[i], i + 1, arr);
        arr.remove(arr.size() - 1);

        // 2. SKIP candidates[i] (and all identical adjacent elements)
        while (i + 1 < candi.length && candi[i] == candi[i + 1]) {
            i++;
        }
        helper(candi, tar, sum, i + 1, arr);
    }

    public List<List<Integer>> combinationSum3(int[] candidates, int target) {
        ans = new ArrayList<>();
        Arrays.sort(candidates); // Required for skipping duplicates
        helper(candidates, target, 0, 0, new ArrayList<>());
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
