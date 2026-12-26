public class Leetcode8 {
    public int myAtoi(String s) {
        int ans=0;
        int n=s.length();
        if(n==0) return ans;
        int idx=0;
        while(idx<n && s.charAt(idx)==' ') idx++;
        if(idx==n) return ans;
        boolean isNeg=false;
        if(s.charAt(idx)=='-'){
            isNeg=true;
            idx++;
        }else if(s.charAt(idx)=='+'){
            idx++;
        }
        while(idx<n && s.charAt(idx)=='0') idx++;
        for(int i=idx; i<n; i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                if(Integer.MAX_VALUE/10 < ans || (Integer.MAX_VALUE/10 == ans && Integer.MAX_VALUE%10<ch-'0')){
                    if(isNeg) return Integer.MIN_VALUE;
                    return Integer.MAX_VALUE;
                }
                ans=ans*10+(ch-'0');
            }else{
                break;
            }
        }
        if(isNeg) return -ans;
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
