public class Leetcode1844 {
    public static String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder(s);
        for(int i=1; i<n; i+=2){
            sb.setCharAt(i, (char)(s.charAt(i-1)+(s.charAt(i)-'0')));
        }
        return sb.toString();    
    }
    public static void main(String[] args) {
        System.out.println(replaceDigits("a1c1e1"));
    }
}
