package HEAPSINJAVA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;
class pair implements Comparable<pair>{
    int ele;
    int freq;
    pair(int ele,int freq){
        this.ele=ele;
        this.freq=freq;
    }
    public int compareTo(pair p){
        if(this.freq==p.freq) return this.ele-p.ele;
        return this.freq-p.freq;
    }
}
public class topkfrequentelement {
    public ArrayList<Integer> topKFreq(int[] arr, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int ele:arr){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        PriorityQueue<pair> pq=new PriorityQueue<>();
        for(int ele:map.keySet()){
            int freq=map.get(ele);
            pq.add(new pair(ele,freq));
            if(pq.size()>k) pq.remove();
        }
        ArrayList<Integer> ans= new ArrayList<>();
        while(pq.size()>0){
            pair top=pq.remove();
           ans.add(top.ele);
        }
        return ans;
    }
}
