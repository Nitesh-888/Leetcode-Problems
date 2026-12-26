import java.util.ArrayList;

public class Leetcode60 {
    int count;
    boolean isFound;
    String ans;
    //brute force
    public void helper(int n, int k, boolean[] visited, String s){
        if(isFound) return;
        if(s.length()==n){
            count++;
            if(count==k){
                isFound=true;
                ans=s;
            }
            return;
        }
        for(int i=1; i<=n; i++){
            if(!visited[i]){
                visited[i]=true;
                helper(n, k, visited, s+String.valueOf(i));
                visited[i]=false;
            }
        }
    }
    public String getPermutation(int n, int k) {
        boolean[] visited=new boolean[n+1];
        count=0;
        isFound=false;
        helper(n, k, visited, "");
        return ans;
    }
    //optimize way(my approach)
    public int fact(int n){
        if(n==0 || n==1) return 1;
        return n*fact(n-1);
    }
    public void helper1(int n, int k, String s, boolean[] visited, int count){
        int len=s.length();
        int remPermu=fact(n-len-1);
        for(int i=1; i<=n; i++){
            if(!visited[i]){
                if(count+remPermu==k){
                    visited[i]=true;
                    StringBuilder sb = new StringBuilder(s).append(i);
                    // Append all remaining unvisited digits in descending order
                    for (int j = n; j >= 1; j--) {
                        if (!visited[j]) {
                            sb.append(j);
                        }
                    }
                    ans = sb.toString();
                    return;                    
               }else if(count+remPermu<k){
                    count+=remPermu;
                }else{
                    visited[i]=true;
                    helper1(n, k, s+i, visited, count);
                    return;
                }
            }
        }
    }
    public String getPermutation1(int n, int k){
        boolean[] visited=new boolean[n+1];
        helper1(n, k, "", visited, 0);
        return ans;
    }

    //optimal way
    public String getPermutation2(int n, int k){
        ArrayList<Integer> nums=new ArrayList<>();
        int fact=1;
        for(int i=1; i<n; i++){
            fact*=i;
            nums.add(i);
        }
        nums.add(n);
        k=k-1;
        StringBuilder ans=new StringBuilder();
        while (true) {
            int idx=k/fact;
            ans.append(nums.get(idx));
            nums.remove(idx);
            if(nums.isEmpty()){
                break;
            }
            k=k%fact;
            fact=fact/nums.size();
        }
        return ans.toString();
    }
    public static void main(String[] args) {
        
    }
}
