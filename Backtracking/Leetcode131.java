package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class Leetcode131 {
    public boolean isPali(StringBuilder s){
        int n=s.length();
        int st=0, end=n-1;
        while (end>st) {
            if(s.charAt(st)!=s.charAt(end)) return false;
            end--;
            st++;
        }
        return true;
    }
    public void helper(String s, int i, List<String> list){
        if(i==s.length()){
            ans.add(new ArrayList<>(list));
            return;
        }
        StringBuilder sb=new StringBuilder();
        for(int j=i; j<s.length(); j++){
            char ch=s.charAt(j);
            sb.append(ch);
            if(isPali(sb)){
                list.add(sb.toString());
                helper(s, j+1, list);
                list.remove(list.size()-1);
            }
        }
    }
    List<List<String>> ans;
    public List<List<String>> partition(String s) {
        ans = new ArrayList<>();
        helper(s, 0, new ArrayList<>());
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
