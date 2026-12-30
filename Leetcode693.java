public class Leetcode693 {
    public boolean hasAlternatingBits(int n) {
        int last=n&1;
        n>>=1;
        while (n>0) {
            int curr=n&1;
            if(curr==last) return false;
            n>>=1;
            last=curr;
        }
        return true;
    }
}
