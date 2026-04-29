package GRAPH;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CycleInUndirectedGraph {
    class Pair{
        int node;
        int parent;
        Pair(int node, int parent){
            this.node=node;
            this.parent=parent;
        }
    }
    public boolean isCycle(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0; i<n; i++){
            ans.add(new ArrayList<>());
        }
        for(int i=0; i<edges.length; i++){
            int u=edges[i][0];
            int v=edges[i][1];
            ans.get(u).add(v);
            ans.get(v).add(u);
        }
        boolean[] visited=new boolean[n];
        for(int i=0; i<n; i++){
            if(!visited[i]){
                if(bfs(i,visited,ans)) return true;
            }
        }
        return false;
    }

    private boolean bfs(int scr, boolean[] visited, ArrayList<ArrayList<Integer>> ans) {
        visited[scr]=true;
        Queue<Pair> q= new LinkedList<>();
        q.add(new Pair(scr,-1));
        while(q.size()>0){
            Pair front=q.remove();
            int node=front.node;
            int parent= front.parent;
            for(int ele: ans.get(node)){
                if(!visited[ele]){
                    q.add(new Pair(ele,node));
                    visited[ele]=true;
                }
                else if(ele!=parent) return true;
            }
        }
        return false;
    }
}
