import java.util.ArrayList;
import java.util.HashMap;

public class Leetcode508 {
    HashMap<Integer, Integer> hm;
    public int helper(TreeNode root){
        if(root==null) return 0;
        int left = helper(root.left);
        int right = helper(root.right);
        int sum=left+right+root.val;
        hm.put(sum, hm.getOrDefault(sum, 0)+1);
        return sum;
    }
    public int[] findFrequentTreeSum(TreeNode root) {
        hm=new HashMap<>();
        int maxFreq=0;
        int maxSum=0;
        helper(root);
        ArrayList<Integer> list=new ArrayList<>();
        for(int key : hm.keySet()){
            int currFreq=hm.get(key);
            if(currFreq>maxFreq){
                maxSum=key;
                maxFreq=currFreq;
                list.clear();
                list.add(maxSum);
            }else if(currFreq==maxFreq){
                list.add(key);
            }
        }
        int[] ans=new int[list.size()];
        for(int i=0; i<list.size(); i++){
            ans[i]=list.get(i);
        }
        return ans;
    }
}
