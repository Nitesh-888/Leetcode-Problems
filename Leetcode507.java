public class Leetcode507 {
    public boolean checkPerfectNumber(int num) {
        int divSum=0;
        for(int i=1; i*i<num; i++){
            if(i==1){
                divSum+=1;
                continue;
            }
            if(num%i==0){
                divSum+=i;
                divSum+=num/i;
            }
        }
        return divSum==num;
    }
}
