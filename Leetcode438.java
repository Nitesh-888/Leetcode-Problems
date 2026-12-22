import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Leetcode438 {
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans=new ArrayList<>();
        int n1=s.length();
        int n2=p.length();
        if(n2>n1) return ans;
        int[] freqP=new int[26];
        int[] freq=new int[26];
        for(int i=0; i<n2; i++){
            freqP[p.charAt(i)-'a']++;
            freq[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(freq, freqP)) ans.add(0);
        int st=1;
        int end=n2;
        while (end<n1) {
            freq[s.charAt(st-1)-'a']--;
            freq[s.charAt(end)-'a']++;
            if(Arrays.equals(freq, freqP)) ans.add(st);
            st++;
            end++;
        }
        return ans;
    }
    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        System.out.println(findAnagrams(s, p));
    }
}
