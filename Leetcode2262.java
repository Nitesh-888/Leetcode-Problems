import java.util.Arrays;

public class Leetcode2262 {
    public long appealSum(String s) {
        int n=s.length();
        long ans=0;
        int[] lastIndex=new int[26];
        Arrays.fill(lastIndex, -1);
        for(int i=0; i<n; i++){
            char ch=s.charAt(i);

            ans+=(long)(i-lastIndex[ch-'a'])*(n-i);
            lastIndex[ch-'a']=i;
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
