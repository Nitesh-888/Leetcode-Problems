import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class Leetcode2462 {
    public static long totalCost(int[] costs, int k, int candidates) {
        int n=costs.length;
        int st=0, end=n-1;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        HashMap<Integer, PriorityQueue<Integer>> hm=new HashMap<>();
        long minCost=0;
        int count=0;
        for(int i=0; i<candidates && end>=st; i++){
            if(end==st){
                pq.add(costs[st]);
            }else{
                pq.add(costs[st]);
                pq.add(costs[end]);
            }
            if(hm.containsKey(costs[st])){
                hm.get(costs[st]).add(st);
            }else{
                PriorityQueue<Integer> temp=new PriorityQueue<>();
                temp.add(st);
                hm.put(costs[st], temp);
            }
            if(hm.containsKey(costs[end])){
                hm.get(costs[end]).add(end);
            }else{
                PriorityQueue<Integer> temp=new PriorityQueue<>();
                temp.add(end);
                hm.put(costs[end], temp);
            }
            st++;
            end--;
        }
        while(end>=st && count<k){
            int curr=pq.remove();
            PriorityQueue<Integer> temp=hm.get(curr);
            int idx=temp.remove();
            if(idx<st){
                pq.add(costs[st]);
                if(hm.containsKey(costs[st])){
                    hm.get(costs[st]).add(st);
                }else{
                    temp=new PriorityQueue<>();
                    temp.add(st);
                    hm.put(costs[st], temp);
                }
                st++;
            }else{
                pq.add(costs[end]);
                if(hm.containsKey(costs[end])){
                    hm.get(costs[end]).add(end);
                }else{
                    temp=new PriorityQueue<>();
                    temp.add(end);
                    hm.put(costs[end], temp);
                }
                end--;
            }
            minCost+=curr;
            count++;
        }
        if(st>end){
            while(count<k){
                minCost+=pq.remove();
                count++;
            }
        }
        return minCost;
    }
    public static long totalCost1(int[] costs, int k, int candidates){
        int n=costs.length;
        int st=0, end=n-1;
        PriorityQueue<int[]> pq=new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        long minCost=0;
        for(int i=0; i<candidates && end>=st; i++){
            if(end==st){
                pq.add(new int[]{costs[st], st});
                st++;
                continue;
            }
            pq.add(new int[]{costs[st], st});
            pq.add(new int[]{costs[end], end});
            st++;
            end--;
        }
        for(int i=0; i<k; i++){
            int[] curr=pq.remove();
            minCost+=curr[0];
            if(end>=st){
                if(curr[1]<st){
                    pq.add(new int[]{costs[st], st});
                    st++;
                }else{
                    pq.add(new int[]{costs[end], end});
                    end--;
                }
            }
        }
        return minCost;
    }
    public static void main(String[] args) {
        int[] costs = new int[]{17, 12, 10, 2, 7, 2, 11, 20, 8};
        int k = 3;
        int candidates = 4;
        System.out.println(totalCost(costs, k, candidates));
        System.out.println(totalCost1(costs, k, candidates));
    }
}
