import java.util.Arrays;
import java.util.HashMap;

public class Leetcode1 {
    //brute force
    public static int[] twoSum(int n[], int target){
        int[] ans=new int[2];
        for(int i=0; i<n.length; i++){
            boolean isFound=false;
            for(int j=i+1; j<n.length; j++){
                if(n[i]+n[j]==target){
                    isFound=true;
                    ans[0]=i;
                    ans[1]=j;
                    break;
                }
            }
            if(isFound){
                break;
            }
        }
        return ans;
    }
    //two pointer approach
    public int[] twoSum1(int[] nums, int target) {
        int n=nums.length;
        int[] ans=new int[2];
        int[][] temp=new int[n][2];
        for(int i=0; i<n; i++){
            temp[i][0]=nums[i];
            temp[i][1]=i;
        }
        int i=0;
        int j=nums.length-1;
        Arrays.sort(temp, (a, b) -> a[0] - b[0]);
        while(i<j){
            int sum=temp[i][0]+temp[j][0];
            if(sum>target){
                j--;
            }else if(sum<target){
                i++;
            }else{
                ans[0]=temp[i][1];
                ans[1]=temp[j][1];
                break;
            }

        }
        return ans;
    }

    //optimal approach
    public int[] twoSum2(int[] nums, int target) {
        int n=nums.length; 
        HashMap<Integer, Integer> hm=new HashMap<>();
        int[] ans = new int[2];
        for(int i=0; i<n; i++){
            int num=nums[i];
            int rem=target-num;
            if(hm.containsKey(rem)){
                ans[0]=hm.get(rem);
                ans[1]=i;
                return ans;
            }else{
                hm.put(num, i);
            }
        }
        return ans;
    }

    public static void printArray(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {

    }
}

