public class Leetcode2914 {
    static String str;
    static int n;
    static Integer[][] costMemo;
    static Integer[] memo;
    public static int getCost(int st, int end){
        if(costMemo[st][end]!=null) return costMemo[st][end];
        int minCost=Integer.MAX_VALUE;
        for(int i=0; i<2; i++){
            int currCost=0;
            for(int j=st; j<=end; j++){
                if(str.charAt(j)!=(char)(i+'0')){
                    currCost++;
                }
            }
            minCost=Math.min(currCost, minCost);
        }
        return costMemo[st][end]=minCost;
    }
    public static int helper(int st){
        if(memo[st]!=null) return memo[st];
        int minCost=Integer.MAX_VALUE;
        for(int end=st+1; end<n; end+=2){
            int remCost=helper(end+1);
            if(remCost==Integer.MAX_VALUE){
                if(end+1==n){
                    remCost=0;
                }else{
                    continue;
                }
            }
            minCost=Math.min(minCost, remCost+getCost(st, end));
        }
        return memo[st]=minCost;
    }
    public static int minChanges(String s) {
        str=s;
        n=s.length();
        costMemo=new Integer[n][n];
        memo=new Integer[n+1];
        return helper(0);
    }

    //Above code still have time complexity O(n2) which still give TLE.
    //optimized way O(n)
    //You actually don't need Dynamic Programming at all! Because any even-length uniform substring 
    // (like "0000") can be broken down into pairs of length 2 ("00" + "00"), you only ever need to check adjacent 
    // pairs of characters:
    public static int minChanges1(String s) {
        int n=s.length();
        int count=0;
        for(int i=0; i<n; i+=2){
            if(s.charAt(i)!=s.charAt(i+1)){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        // str="1001";
        System.out.println(minChanges1("10"));
        // System.out.println(getCost(0, 3));
    }
}
