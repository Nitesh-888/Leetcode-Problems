import java.util.Stack;

public class Leetcode32 {
    public int longestValidParentheses(String s) {
        Stack<Integer> stk=new Stack<>();
        stk.push(-1);
        int n=s.length();
        int ans=0;
        for(int i=0; i<n; i++){
            char ch=s.charAt(i);
            if(ch=='('){
                stk.push(i);
            }else{
                stk.pop();
                if(stk.isEmpty()){
                    stk.push(i);
                }else{
                    ans=Math.max(ans, i-stk.peek());
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
