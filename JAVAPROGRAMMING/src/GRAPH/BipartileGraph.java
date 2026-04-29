package GRAPH;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BipartileGraph {
    public boolean isBipartite(int n, int[][] edges) {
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
        int[] color=new int[n];
        Arrays.fill(color,-1);

        for(int i=0; i<n; i++){
            if(color[i]==-1){
                Queue<Integer> q= new LinkedList<>();
                q.add(i);
                color[i]=0;

                while(q.size()>0){
                    int front=q.remove();
                    for(int ele:ans.get(front)){
                        if(color[ele]==-1){
                            color[ele]=1-color[front];
                            q.add(ele);
                        }
                        else if(color[ele]==color[front]) return false;
                    }
                }
            }
        }
        return true;
    }
}
