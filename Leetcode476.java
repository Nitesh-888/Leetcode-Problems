public class Leetcode476 {
    public int findComplement(int num) {
        int digCount=0;
        int temp=num;
        while (temp>0) {
            digCount+=1;
            temp>>=1;
        }
        int bitmask=(1<<digCount)-1;
        return bitmask^num;
    }
}
