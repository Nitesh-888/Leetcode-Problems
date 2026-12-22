public class Leetcode3983 {
    public static boolean canMakeSubsequence(String s, String t) {
        int n1=s.length();
        int n2=t.length();    
        int[] pre=new int[n1];
        pre[0]=-1;
        for(int i=1; i<n1; i++){
            int tar=s.charAt(i-1);
            boolean isFound=false;
            for(int j=pre[i-1]+1; j<n2; j++){
                if(tar==t.charAt(j)){
                    pre[i]=j;
                    isFound=true;
                    break;
                }
            }
            if(!isFound) {
                for(int j=i; j<n1; j++){
                    pre[j]=n2;
                }
                break;
            }
        }

        int[] suff=new int[n1];
        suff[n1-1]=n2;
        for(int i=n1-2; i>=0; i--){
            int tar=s.charAt(i+1);
            boolean isFound=false;
            for(int j=suff[i+1]-1; j>=0; j--){
                if(tar==t.charAt(j)){
                    suff[i]=j;
                    isFound=true;
                    break;
                }
            }
            if(!isFound) {
                for(int j=i; j>=0; j--){
                    suff[j]=-1;
                }
                break;
            }
        }
        for(int i=0; i<n1; i++){
            if(i==0 && suff[i]>0) return true;
            if(i==n1-1 && pre[i]<n2-1) return true;
            if(suff[i]-pre[i]>1) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println(canMakeSubsequence("cat", "chat"));
    }
}
