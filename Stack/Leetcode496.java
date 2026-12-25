package Stack;
import java.util.Stack;
import java.util.HashMap;

class Leetcode496 {
    // time : O(n1*n2)
    // space : O(1)
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int[] ans=new int[n1];
        int idx=0;
        for(int i=0; i<n1; i++){
            int curr=nums1[i];
            for(int j=0; j<n2; j++){
                if(curr==nums2[j]){
                    boolean isFound=false;
                    for(int k=j+1; k<n2; k++){
                        if(curr<nums2[k]){
                            ans[idx++]=nums2[k];
                            isFound=true;
                            break;
                        }
                    }
                    if(!isFound){
                        ans[idx++]=-1;
                    }
                    break;
                }
            }
        }
        return ans;
    }

    //optimized approach
    // time : O(n1+n2)
    // space : O(n2)
    public int[] nextGreaterElement2(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int[] ans=new int[n1];
        HashMap<Integer, Integer> nextGre=new HashMap<>();
        Stack<Integer> s=new Stack<>();
        for(int i=n2-1; i>=0; i--){
            int curr=nums2[i];
            while(!s.isEmpty() && curr>=s.peek()){
                s.pop();
            }
            if(s.isEmpty()){
                nextGre.put(curr, -1);
            }else{
                nextGre.put(curr, s.peek());
            }
            s.push(curr);
        }

        for(int i=0; i<n1; i++){
            int curr=nums1[i];
            ans[i]=nextGre.get(curr);
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
