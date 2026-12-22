import java.util.Arrays;
import java.util.PriorityQueue;

public class Leetcode2542 {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int n=nums1.length;
        int[][] pairs=new int[n][2];
        for(int i=0; i<n; i++){
            pairs[i][0]=nums1[i];
            pairs[i][1]=nums2[i];
        }
        Arrays.sort(pairs, (a, b) -> b[1]-a[1]);
        long sum=0;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0; i<k; i++){
            pq.add(pairs[i][0]);
            sum+=pairs[i][0];
        }
        long ans=sum*pairs[k-1][1];
        for(int i=k; i<n; i++){
            if(pq.peek()<pairs[i][0]){
                sum-=pq.remove();
                sum+=pairs[i][0];
                pq.add(pairs[i][0]);
                ans=Math.max(ans, sum*pairs[i][1]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}