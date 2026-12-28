public class Leetcode441 {
    public int arrangeCoins(int n) {
        long sum=0;
        int ans=0;
        for(int i=1; i<=n; i++){
            if(sum+i==n){
                ans=i;
                break;
            }else if(sum+i<n){
                sum+=i;
            }else{
                ans=i-1;
                break;
            }
        }
        return ans;
    }

    //optimize way using binary search
    public int arrangeCoins1(int n) {
        int ans=0;
        int st=1, end=n;
        while(end>=st){
            int mid=st+(end-st)/2;
            long sum=(long)mid*(mid+1)/2;
            if(sum==n){
                ans=mid;
                break;
            }else if(sum<n){
                ans=mid;
                st=mid+1;
            }else{
                end=mid-1;
            }
        }
        return ans;
    }
}
