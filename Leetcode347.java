import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

public class Leetcode347 {
    public static int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        Arrays.sort(nums);
        PriorityQueue<int[]> pq=new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[1]).reversed());
        int count=1;
        int prev=nums[0];
        for(int i=1; i<n; i++){
            if(nums[i]!=prev){
                pq.add(new int[]{prev, count});
                count=1;
            }else{
                count++;
            }
            prev=nums[i];
        }
        pq.add(new int[]{prev, count});
        System.out.println(pq);
        int[] ans = new int[k];
        for(int i=0; i<k; i++){
            ans[i]=pq.remove()[0];
        }
        return ans;
    }

    public static int[] topKFrequent2(int[] nums, int k){
        int n=nums.length;
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        //highest freq cannot exceed the n(number of element in ther array)
        List<List<Integer>> list = new ArrayList<>(n+1);
        for(int i=0; i<=n; i++){
            list.add(new ArrayList<>());
        }
        for(int key : freqMap.keySet()){
            int currFreq=freqMap.get(key);
            list.get(currFreq).add(key);
        }
        int[] ans=new int[k];
        int idx=0;
        for(int i=n; i>=0 && idx<k; i--){
            List<Integer> curr=list.get(i);
            for(int j=0; j<curr.size() && idx<k; j++){
                ans[idx++]=curr.get(j);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 1, 1, 2, 2, 3};
        int k = 2;
        System.out.println(topKFrequent(nums, k));
    }
}
