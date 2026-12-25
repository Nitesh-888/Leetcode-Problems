public class Leetcode672 {
    public int flipLights(int n, int presses) {
        n=Math.min(n, 3);
        if(presses==0) return 1;
        if(n==1){
            return 2;
        }else if(n==2){
            return (presses==1)?3:4;
        }else {
            return (presses==1)?4:(presses==2)?7:8;
        }
    }
    public static void main(String[] args) {
        
    }
}
