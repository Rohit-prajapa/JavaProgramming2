package GRAPH;

import java.util.LinkedList;
import java.util.Queue;

public class RottenOrange {
    class Triplet {
        int row;
        int col;
        int time;

        Triplet(int row, int col, int time) {
            this.row = row;
            this.col = col;
            this.time = time;
        }
    }
    public int orangesRot(int[][] arr) {
        int n=arr.length;
        int m=arr[0].length;
        Queue<Triplet> q = new LinkedList<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(arr[i][j]==2){
                    q.add(new Triplet(i,j,0));
                }
            }
        }
        int maxtime=0;
        while(q.size()>0){
            Triplet front=q.remove();
            int row=front.row;
            int col= front.col;
            int time= front.time;
            maxtime=Math.max(maxtime,time);

            //roting left (row,col-1);
            if(col-1>=0 && arr[row][col-1]==1){
                arr[row][col-1]=2;
                q.add(new Triplet(row,col-1,time+1));
            }
            // roting right (row,col+1)
            if(col+1<m && arr[row][col+1]==1){
                arr[row][col+1]=2;
                q.add(new Triplet(row,col+1,time+1));
            }

            //roting up (row-1,col)
            if(row-1>=0 && arr[row-1][col]==1){
                arr[row-1][col]=2;
                q.add(new Triplet(row-1,col,time+1));
            }

            //roting down (row+1,col)
            if(row+1<n && arr[row+1][col]==1){
                arr[row+1][col]=2;
                q.add(new Triplet(row+1,col,time+1));
            }
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(arr[i][j]==1){
                    return -1;
                }
            }
        }
        return maxtime;
    }
}