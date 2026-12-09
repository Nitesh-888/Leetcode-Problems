import java.util.HashMap;
import java.util.HashSet;

public class Leetcode2301 {
    public static boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> hm=new HashMap<>();
        for(int i=0; i<mappings.length; i++){
            if(hm.containsKey(mappings[i][0])){
                hm.get(mappings[i][0]).add(mappings[i][1]);
            }else{
                HashSet<Character> hs=new HashSet<>();
                hs.add(mappings[i][1]);
                hm.put(mappings[i][0], hs);
            }
        }
        for(int i=0; i<=s.length()-sub.length(); i++){
            int idx=i;
            int subIdx=0;
            while(subIdx<sub.length()){
                char ch1=s.charAt(idx);
                char ch2=sub.charAt(subIdx);
                if(ch1==ch2 || (hm.containsKey(ch2) && hm.get(ch2).contains(ch1))){
                    idx++;
                    subIdx++;
                }else{
                    break;
                }
                if(subIdx==sub.length()){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
    }
}
