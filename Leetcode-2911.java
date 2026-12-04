class Leetcode2911 {
    int n;
    String str;
    Integer[][] costMemo;
    Integer[][] memo;
    public int getCost(int st, int end){
        if(costMemo[st][end]!=null) return costMemo[st][end];
        int minCost=Integer.MAX_VALUE;
        int len=end-st+1;
        for(int d=1; d<len; d++){
            if(len%d!=0) continue;
            int cost=0;
            for(int group=0; group<d; group++){
                int l=st+group, r=end-d+1+group;
                while(r>l){
                    if(str.charAt(l)!=str.charAt(r)) {
                        cost++;
                    }
                    l+=d;
                    r-=d;
                }
            }
            minCost=Math.min(minCost, cost);

        }
        return costMemo[st][end]=minCost;
    }
    public int helper(int st, int k){
        if((n-st)/2<k) return Integer.MAX_VALUE;
        if(k==0){
            if(st==n) return 0;
            return Integer.MAX_VALUE;
        }
        if(memo[st][k]!=null) return memo[st][k];
        int minCost=Integer.MAX_VALUE;
        for(int end=st+1; end<n; end++){
            int remCost=helper(end+1, k-1);
            if(remCost==Integer.MAX_VALUE) continue;
            minCost=Math.min(minCost, getCost(st, end)+remCost);
        }
        return memo[st][k]=minCost;
    }
    public int minimumChanges(String s, int k) {
        n=s.length();
        str=s;
        costMemo = new Integer[n][n];
        memo = new Integer[n][k + 1];

        return helper(0, k);
    }
}
