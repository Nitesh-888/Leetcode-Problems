public class Leetcode504 {
    public String convertToBase7(int num) {
        int ans=0;
        int mul=1;
        boolean isNeg=false;
        if(num<0){
            isNeg=true;
            num=-num;
        }
        while (num>0) {
            int lg=num%7;
            ans+=lg*mul;
            num/=7;
            mul*=10;
        }
        if(isNeg) ans=-ans;
        return String.valueOf(ans);
    }
}
