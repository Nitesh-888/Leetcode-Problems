import java.util.Arrays;

public class Leetcode451 {
    public String frequencySort(String s) {
        int n=s.length();
        StringBuilder ans=new StringBuilder();
        int[][] freq=new int[128][2];
        //store ascii values
        for(int i=0; i<128; i++){
            freq[i][0]=i;
        }
        for(int i=0; i<n; i++){
            freq[s.charAt(i)][1]++;
        }
        Arrays.sort(freq, (a, b)->b[1]-a[1]);
        for(int i=0; i<128; i++){
            int currFreq=freq[i][1];
            if(currFreq==0) break;
            char ch=(char)freq[i][0];
            for(int j=0; j<currFreq; j++){
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}
