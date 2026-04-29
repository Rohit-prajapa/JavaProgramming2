package GRAPH;

import java.util.LinkedList;
import java.util.Queue;

public class numberOfEnclave {
    class Pair {
        int row;
        int col;
        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
    int numberOfEnclaves(int[][] arr) {
        int n=arr.length;
        int m=arr[0].length;
        Queue<Pair> q = new LinkedList<>();
       for(int j=0; j<m; j++){
           if(arr[0][j]==1){
               arr[0][j]=-1;
               q.add(new Pair(0,j));
           }
           if(arr[m-1][j]==1){
               arr[m-1][j]=-1;
               q.add(new Pair(n-1,j));
           }
       }
        for(int i=0; i<n; i++){
            if(arr[i][0]==1){
                arr[1][0]=-1;
                q.add(new Pair(i,0));
            }
            if(arr[i][n-1]==1){
                arr[i][n-1]=-1;
                q.add(new Pair(0,n-1));
            }
        }
        while(q.size()>0){
            Pair front=q.remove();
            int row=front.row;
            int col= front.col;

            //roting left (row,col-1);
            if(col-1>=0 && arr[row][col-1]==1){
                arr[row][col-1]=-1;
                q.add(new Pair(row,col-1));
            }
            // roting right (row,col+1)
            if(col+1<m && arr[row][col+1]==1){
                arr[row][col+1]=-1;
                q.add(new Pair(row,col+1));
            }

            //roting up (row-1,col)
            if(row-1>=0 && arr[row-1][col]==1){
                arr[row-1][col]=-1;
                q.add(new Pair(row-1,col));
            }

            //roting down (row+1,col)
            if(row+1<n && arr[row+1][col]==1){
                arr[row+1][col]=-1;
                q.add(new Pair(row+1,col));
            }
        }
        int count=0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(arr[i][j]==1) count++;
            }
        }
        return count;
    }
}
