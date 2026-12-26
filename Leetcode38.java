public class Leetcode38 {
    //recursive approach
    public String countAndSay(int n) {
        if(n==1) return "1";
        String s=countAndSay(n-1);
        int count=1;
        char prev=s.charAt(0);
        StringBuilder ans=new StringBuilder();
        for(int i=1; i<s.length(); i++){
            char curr=s.charAt(i);
            if(curr==prev) {
                count++;
            }else{
                ans.append(count).append(prev);
                prev=curr;
                count=1;
            }
        }
        ans.append(count).append(prev);
        return ans.toString();
    }
    //iterative approach
    public String countAndSay1(int n){
        String s="1";
        if(n==1) return s;
        for(int i=1; i<n; i++){
            int count=1;
            char prev=s.charAt(0);
            StringBuilder sb=new StringBuilder();
            for(int j=1; j<s.length(); j++){
                char curr=s.charAt(j);
                if(curr==prev) {
                    count++;
                }else{
                    sb.append(count).append(prev);
                    prev=curr;
                    count=1;
                }
            }
            sb.append(count).append(prev);
            s=sb.toString();
        }
        return s;
    }
    public static void main(String[] args) {
        
    }
}
