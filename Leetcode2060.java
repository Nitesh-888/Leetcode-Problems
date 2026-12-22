import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Leetcode2060 {
    public void helper(String s, int i, HashMap<Integer, Character> hm, int len, HashMap<Integer, List<HashMap<Integer, Character>>> ans){
        if (i==s.length()) {
            ans.putIfAbsent(len, new ArrayList<>());
            ans.get(len).add(new HashMap<>(hm));
            return;
        }
        char ch=s.charAt(i);
        if(ch>='1' && ch<='9'){
            helper(s, i+1, hm, len+(ch-'0'), ans);
            if(i+1<s.length()){
                int ch2=s.charAt(i+1)-'0';
                if(ch2>=1 && ch2<=9){
                    helper(s, i+2, hm, len+((ch-'0')*10+ch2), ans);
                    if(i+2<s.length()){
                        int ch3=s.charAt(i+2)-'0';
                        if(ch3>=1 && ch3<=9){
                            helper(s, i+3, hm, len+((ch-'0')*100+ch2*10+ch3), ans);
                        }
                    }
                }
            }
        }else{
            hm.put(len, ch);
            helper(s, i+1, hm, len+1, ans);
            hm.remove(len);
        }
    }
    public boolean possiblyEquals(String s1, String s2) {
        HashMap<Integer, List<HashMap<Integer, Character>>> hm1=new HashMap<>();
        HashMap<Integer, List<HashMap<Integer, Character>>> hm2=new HashMap<>();
        helper(s1, 0, new HashMap<>(), 0, hm1);
        helper(s2, 0, new HashMap<>(), 0, hm2);
        for(int len : hm1.keySet()){
            if(hm2.containsKey(len)){
                for (HashMap<Integer, Character> a : hm1.get(len)) {
                    for (HashMap<Integer, Character> b : hm2.get(len)) {
                        boolean isEqual = true;
                        for (int idx : a.keySet()) {
                            if (b.containsKey(idx) && !a.get(idx).equals(b.get(idx))) {
                                isEqual = false;
                                break;
                            }
                        }
                        if (isEqual) return true;
                    }
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
    }
}
