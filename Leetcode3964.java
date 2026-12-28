public class Leetcode3964 {
    // time complexity : O(N^2) gives TLE
    public int minLights(int[] lights) {
        int n=lights.length;
        boolean[] isVisible=new boolean[n];
        for(int i=0; i<n; i++){
            int curr=lights[i];
            if(curr==0) continue;
            int left=Math.max(0, i-curr);
            int right=Math.min(n-1, i+curr);
            for(int j=left; j<=right; j++){
                if(!isVisible[j]) isVisible[j]=true;
            }
        }
        int count=0;
        for(int i=0; i<n; i++){
            if(!isVisible[i]){
                if(i+1<n){
                    isVisible[i+1]=true;
                    isVisible[i]=true;
                    if(i+2<n) isVisible[i+2]=true;
                }else{
                    isVisible[i]=true;
                }
                count++;
            }
        }
        return count;
    }

    //time complexity : O(n)
    //Difference array technique
    public int minLights1(int[] lights){
        int n=lights.length;
        int[] diff=new int[n];
        for(int i=0; i<n; i++){
            int curr=lights[i];
            if(curr==0) continue;
            int left=Math.max(i-curr, 0);
            int right=Math.min(i+curr, n-1);
            diff[left]+=1;
            if(right+1<n) diff[right+1]=-1;
        }
        int cumSum=0;
        int count=0;
        for(int i=0; i<n; i++){
            cumSum+=diff[i];
            if(cumSum==0){
                cumSum=1;
                if(i+3<n){
                    diff[i+3]-=1;
                }
                count++;
            }
        }
        return count;
    }
}
