package LinkList;
import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int odd=0, even=0, pos=0, neg=0;
        for(int i=0; i<n; i++){
            int a = sc.nextInt();
            if((a&1)==1){
                odd++;
            }else{
                even++;
            }
            if(a>0){
                pos++;
            }else if(a<0){
                neg++;
            }
        }
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
        System.out.println("Positive: " + pos);
        System.out.println("Negative: " + neg);
        sc.close();
    }
}
