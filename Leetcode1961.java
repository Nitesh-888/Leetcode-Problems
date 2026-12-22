public class Leetcode1961 {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        StringBuilder sb=new StringBuilder();
        for(int i=0; i<n; i++){
            sb.append(words[i]);
            if(s.equals(sb.toString())) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        
    }
}
