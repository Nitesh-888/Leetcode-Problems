import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Leetcode15 {


    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
        HashMap<Integer, Integer> hm=new HashMap<>();
        for(int i=0; i<n; i++){
            hm.put(nums[i], i);
        }
        
        HashSet<ArrayList<Integer>> hs=new HashSet<>();
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                int tar=-(nums[i]+nums[j]);
                if(hm.containsKey(tar) && hm.get(tar)>j){
                    ArrayList<Integer> triplet=new ArrayList<>();
                    triplet.add(nums[i]);
                    triplet.add(nums[j]);
                    triplet.add(nums[hm.get(tar)]);
                    Collections.sort(triplet);
                    hs.add(triplet);
                }
            }
        }
        return new ArrayList<>(hs);
    }

    public List<List<Integer>> threeSum1(int[] nums) {
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();
        HashSet<List<Integer>> hs=new HashSet<>();
        for(int i=0; i<n; i++){
            int sum=-nums[i];
            HashSet<Integer> temp=new HashSet<>();
            for(int j=i+1; j<n; j++){
                int tar=sum-nums[j];
                if(temp.contains(tar)){
                    List<Integer> triplet=new ArrayList<>();
                    triplet.add(nums[i]);
                    triplet.add(nums[j]);
                    triplet.add(tar);
                    Collections.sort(triplet);
                    if(!hs.contains(triplet)){
                        hs.add(triplet);
                        ans.add(triplet);
                    }
                }
                temp.add(nums[j]);
            }
        }
        return ans;
    }

    //optimal approach
    public List<List<Integer>> threeSum2(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0; i<n; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            int tar=-nums[i];
            int st=i+1, end=n-1;
            while (st<end) {
                int sum=nums[st]+nums[end];
                if(sum==tar){
                    List<Integer> triplet=new ArrayList<>();
                    triplet.add(nums[st]);
                    triplet.add(nums[end]);
                    triplet.add(nums[i]);
                    ans.add(triplet);
                    while(st<end && nums[st+1]==nums[st]) st++;
                    while(st<end && nums[end-1]==nums[end]) end--;
                    st++;
                    end--;
                }else if(sum>tar){
                    end--;
                }else{
                    st++;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
