import java.util.Queue;
import java.util.LinkedList;

public class Leetcode649 {
    public static String predictPartyVictory(String senate) {
        int n=senate.length();
        Queue<Character> q=new LinkedList<>();
        int rBan=0, dBan=0;
        for(int i=0; i<n; i++){
            char curr=senate.charAt(i);
            if(curr=='R'){
                if(rBan==0){
                    dBan++;
                    q.add(curr);
                }else{
                    rBan--;
                }
            }else{
                if(dBan==0){
                    rBan++;
                    q.add(curr);
                }else{
                    dBan--;
                }
            }
        }
        q.add(null);
        boolean isChanged=true;
        while(isChanged) {
            isChanged=false;
            char prev=q.peek();
            while(q.peek()!=null){
                char curr=q.remove();
                if(curr=='R'){
                    if(rBan==0){
                        dBan++;
                        q.add(curr);
                    }else{
                        rBan--;
                    }
                }else{
                    if(dBan==0){
                        rBan++;
                        q.add(curr);
                    }else{
                        dBan--;
                    }
                }
                if(prev!=curr) isChanged=true;
            }
            q.remove();
            q.add(null);
        }   
        if(q.peek()=='R'){
            return "Radiant";
        }else{
            return "Dire";
        }
    }
    public static void main(String[] args) {
        String senate = "RD";
        System.out.println(predictPartyVictory(senate));
    }
}
