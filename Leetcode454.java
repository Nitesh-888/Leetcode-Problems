import java.util.HashMap;

public class Leetcode454 {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int n=nums1.length;
        HashMap<Integer, Integer> hm=new HashMap<>();
        for(int i=0; i<n; i++){
            int curr=nums3[i];
            for(int j=0; j<n; j++){
                int sum=curr+nums4[j];
                hm.put(sum, hm.getOrDefault(sum, 0)+1);
            }
        }
        int ans=0;
        for(int i=0; i<nums1.length; i++){
            int curr=nums1[i];
            for(int j=0; j<nums2.length; j++){
                int tar=-(curr+nums2[j]);
                if(hm.containsKey(tar)) ans+=hm.get(tar);
            }
        }
        return ans;
    }
}
