import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Leetcode187 {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> ans=new ArrayList<>();
        HashSet<String> ansSet=new HashSet<>();
        int n=s.length();
        if(n<10) return ans;
        StringBuilder sb=new StringBuilder(s.substring(0, 10));
        HashSet<String> hs=new HashSet<>();
        hs.add(sb.toString());
        int end=10;
        while (end<n) {
            sb.deleteCharAt(0);
            sb.append(s.charAt(end));
            String curr=sb.toString();
            if(hs.contains(curr) && !ansSet.contains(curr)){
                ansSet.add(curr);
                ans.add(curr);
            }else{
                hs.add(curr);
            }
            end++;
        }
        return ans;
    }

    //slightly optimize
    public List<String> findRepeatedDnaSequences1(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> repeated = new HashSet<>();

        for (int i = 0; i <= s.length() - 10; i++) {
            String curr = s.substring(i, i + 10);
            if (!seen.add(curr)) {
                repeated.add(curr);
            }
        }
        return new ArrayList<>(repeated);
    }
}
