import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Leetcode763 {
    public static List<Integer> partitionLabels(String s) {
        List<Integer> ans=new ArrayList<>();
        int n=s.length();
        int[] freq=new int[26];
        for(int i=0; i<n; i++){
            freq[s.charAt(i)-'a']++;
        }
        HashSet<Character> hs=new HashSet<>();
        int len=0;
        for(int i=0; i<n;){
            char ch=s.charAt(i++);
            if(freq[ch-'a']==1){
                ans.add(1);
            }else{
                hs.add(ch);
                freq[ch-'a']--;
                len++;
                while (!hs.isEmpty()) {
                    ch=s.charAt(i++);
                    if(hs.contains(ch)){
                        if(freq[ch-'a']==1){
                            hs.remove(ch);
                        }
                    }else{
                        if(freq[ch-'a']>1){
                            hs.add(ch);
                        }
                    }
                    freq[ch-'a']--;
                    len++;
                }
                ans.add(len);
                len=0;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String s = "ababcbacadefegdehijhklij";
        System.out.println(partitionLabels(s));
    }
}
