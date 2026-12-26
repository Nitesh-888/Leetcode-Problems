import java.util.ArrayList;
import java.util.List;

public class Leetcode3842 {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn=new boolean[101];
        int n=bulbs.size();
        for(int i=0; i<n; i++){
            isOn[bulbs.get(i)]=(isOn[bulbs.get(i)]==true)?false:true;
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=1; i<=100; i++){
            if(isOn[i]){
                ans.add(i);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
