package GRAPH;

import java.util.LinkedList;
import java.util.Queue;

public class numberOfIsland {
    public int numIslands(char[][] arr) {
        int n=arr.length;
        int m=arr[0].length;
        boolean[][] visited= new boolean[n][m];
        int count=0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(arr[i][j]=='1' && !visited[i][j]){
                    Queue<int[]> q= new LinkedList<>();
                    q.add(new int[]{i,j});
                    visited[i][j]=true;

                    while(q.size()>0){
                        int[] curr=q.remove();
                        int r=curr[0];
                        int c=curr[1];

                        int[] dr = {-1, 1, 0, 0};
                        int[] dc = {0, 0, -1, 1};

                        for(int k=0; k<4; k++){
                            int nr = r + dr[k];
                            int nc = c + dc[k];

                            if(nr>=0 && nc>=0 && nr<n && nc<m && arr[i][j]=='1' && !visited[i][j]){
                                q.add(new int[]{nr,nc});
                                visited[nr][nc]=true;
                            }
                        }
                    }
                    count++;
                }
            }
        }
        return count;
    }
}
