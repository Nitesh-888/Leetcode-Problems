import java.util.ArrayList;
import java.util.List;

public class Leetcode728 {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans=new ArrayList<>();
        for(int i=left; i<=right; i++){
            int temp=i;
            boolean isSelfDiv=true;
            while (temp>0) {
                int lg=temp%10;
                if(lg==0 || i%lg!=0){
                    isSelfDiv=false;
                    break;
                }
                temp/=10;
            }
            if(isSelfDiv) ans.add(i);
        }
        return ans;
    }
}
