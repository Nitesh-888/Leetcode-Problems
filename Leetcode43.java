public class Leetcode43 {
    public static String multiply(String num1, String num2) {
        int m=num1.length();
        int n=num2.length();
        int[] ans=new int[m+n];
        num1=new StringBuilder(num1).reverse().toString();
        num2=new StringBuilder(num2).reverse().toString();
        for(int i=0; i<m; i++){
            int n1=num1.charAt(i)-'0';
            for(int j=0; j<n; j++){
                int n2=num2.charAt(j)-'0';
                int res=n1*n2 + ans[i+j];
                ans[i+j]=res%10;
                ans[i+j+1]+=res/10;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=m+n-1; i>=0; i--){
            int num=ans[i];
            if(sb.isEmpty() && num==0) continue;
            sb.append(num);
        }
        return sb.length()==0?"0":sb.toString();
    }
    //slightly optimized
    public static String multiply1(String num1, String num2) {
        int m=num1.length();
        int n=num2.length();
        int[] ans=new int[m+n];
        for(int i=m-1; i>=0; i--){
            int n1=num1.charAt(i)-'0';
            for(int j=n-1; j>=0; j--){
                int n2=num2.charAt(j)-'0';
                int res=n1*n2 + ans[i+j+1];
                ans[i+j+1]=res%10;
                ans[i+j]+=res/10;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int num:ans){
            if(sb.isEmpty() && num==0) continue;
            sb.append(num);
        }
        return sb.length()==0?"0":sb.toString();
    }
    public static void main(String[] args) {
        String num1 = "12";
        String num2 = "3";
        System.out.println(multiply(num1, num2));
    }
}
