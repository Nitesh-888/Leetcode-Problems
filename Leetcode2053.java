import java.util.HashMap;

public class Leetcode2053 {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> hm=new HashMap<>();
        for(String s:arr){
            hm.put(s, hm.getOrDefault(s, 0)+1);
        }
        int pos=0;
        for(int i=0; i<arr.length; i++){
            if(hm.get(arr[i])==1) pos++;
            if(pos==k){
                return arr[i];
            }
        }
        return "";
    }
}
