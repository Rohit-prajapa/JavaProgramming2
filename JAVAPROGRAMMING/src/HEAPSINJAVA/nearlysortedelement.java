package HEAPSINJAVA;

import java.util.PriorityQueue;

public class nearlysortedelement {
    public void nearlySorted(int[] arr, int k) {
        int idx=0;
        PriorityQueue<Integer> pq= new PriorityQueue<>();
        for(int ele: pq){
            pq.add(ele);
            if(pq.size()>k){
                int top=pq.remove();
                arr[idx]=top;
                idx++;
            }

        }
        while(pq.size()>0){
            int top=pq.remove();
            arr[idx]=top;
            idx++;
        }
    }
}
