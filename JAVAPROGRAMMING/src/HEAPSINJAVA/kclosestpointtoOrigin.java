package HEAPSINJAVA;

import java.util.ArrayList;
import java.util.PriorityQueue;

class triplet implements Comparable<triplet>{
    int dist;
    int x;
    int y;

    triplet(int dist, int x, int y){
        this.dist = dist;
        this.x = x;
        this.y = y;
    }

    @Override
    public int compareTo(triplet t){
        return Integer.compare(t.dist, this.dist);
    }
}

public class kclosestpointtoOrigin {

    public ArrayList<ArrayList<Integer>> kClosest(int[][] points, int k) {
        PriorityQueue<triplet> pq = new PriorityQueue<>();

        for(int[] point : points){
            int x = point[0];
            int y = point[1];
            int dist = x*x + y*y;

            pq.add(new triplet(dist, x, y));

            if(pq.size() > k){
                pq.poll();
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        while(!pq.isEmpty()){
            triplet top = pq.poll();
            ArrayList<Integer> temp = new ArrayList<>();
            temp.add(top.x);
            temp.add(top.y);
            ans.add(temp);
        }

        return ans;
    }

    public static void main(String[] args) {

        kclosestpointtoOrigin obj = new kclosestpointtoOrigin();

        int[][] points = {
                {1, 3},
                {-2, 2},
                {5, 8}
        };

        int k = 2;

        ArrayList<ArrayList<Integer>> result = obj.kClosest(points, k);

        for (ArrayList<Integer> point : result) {
            System.out.println(point);
        }
    }
}
