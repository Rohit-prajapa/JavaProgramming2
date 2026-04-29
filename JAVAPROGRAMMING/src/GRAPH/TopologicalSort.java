package GRAPH;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class TopologicalSort {
    public ArrayList<Integer> topoSort(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0; i<n; i++){
            ans.add(new ArrayList<>());
        }
        int[] indegree=new int[n];
        for(int i=0; i<edges.length; i++){
            int u=edges[i][0];
            int v=edges[i][1];
            ans.get(u).add(v);
            indegree[v]++;
        }
        Queue<Integer> q= new LinkedList<>();
        for(int i=0; i<n; i++){
            if(indegree[i]==0) q.add(i);
        }
        ArrayList<Integer> a=new ArrayList<>();
        while(q.size()>0){
            int front=q.remove();
            a.add(front);
            for(int ele:ans.get(front)){
                if(indegree[ele]!=0){
                    indegree[ele]--;
                    if(indegree[ele]==0) q.add(ele);
                }
            }
        }
       return a;
    }
}