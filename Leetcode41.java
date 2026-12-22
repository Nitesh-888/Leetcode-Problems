import java.util.HashSet;

public class Leetcode41 {
    //time complexity : O(n)
    // space complexity : O(n)
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        for(int num : nums){
            hs.add(num);
        }
        int i=1;
        while(hs.contains(i)){
            i++;
        }
        return i;
    }

    // time complexity : O(n)
    // space complexity : O(1)
    public int firstMissingPositive1(int[] nums){
        int n=nums.length;
        boolean contains1=false;
        for(int i=0; i<n; i++){
            if(nums[i]==1){
                contains1=true;
            }
            if(nums[i]<=0 || nums[i]>n){
                nums[i]=1;
            }
        }
        if(!contains1) return 1;
        for(int i=0; i<n; i++){
            int curr=Math.abs(nums[i]);
            if(nums[curr-1]<0) continue;
            nums[curr-1]*=-1;
        }
        for(int i=0; i<n; i++){
            if(nums[i]>0) return i+1;
        }
        return n+1;
    }
    public static void main(String[] args) {
        
    }
}
