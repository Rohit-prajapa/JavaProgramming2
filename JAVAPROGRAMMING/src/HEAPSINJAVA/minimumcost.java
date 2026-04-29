package HEAPSINJAVA;

import java.util.PriorityQueue;

public class minimumcost {
    public static int minCost(int[] arr) {
        PriorityQueue<Integer> pq= new PriorityQueue<>();
        for(int ele:arr){
            pq.add(ele);
        }
        int totalcost=0;
        while(pq.size()>1){
            int first=pq.remove();
            int second=pq.remove();
            int cost=first+second;

            totalcost=totalcost+cost;
            pq.add(cost);
        }
return totalcost;
    }
}
