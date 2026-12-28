import java.util.ArrayList;
import java.util.List;

public class Leetcode89 {
    public List<Integer> grayCode(int n) {
        if(n==1) {
            List<Integer> list=new ArrayList<>();
            list.add(0);
            list.add(1);
            return list;
        }
        List<Integer> arr=grayCode(n-1);
        List<Integer> ans=new ArrayList<>();
        for(int i=0; i<arr.size(); i++){
            ans.add(arr.get(i));
        }
        for(int i=arr.size()-1; i>=0; i--){
            int num=arr.get(i);
            int bitmask=1<<n-1;
            ans.add(num|bitmask);
        }
        return ans;
    }
    //slightly optimized
    public List<Integer> grayCode1(int n) {
        if(n==1) {
            List<Integer> list=new ArrayList<>();
            list.add(0);
            list.add(1);
            return list;
        }
        List<Integer> ans=grayCode(n-1);
        for(int i=ans.size()-1; i>=0; i--){
            int num=ans.get(i);
            int bitmask=1<<n-1;
            ans.add(num|bitmask);
        }
        return ans;
    }
}
