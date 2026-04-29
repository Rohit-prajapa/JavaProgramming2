package GRAPH;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class distanceOfNearestCell {
    class Triple {
        int row;
        int col;
        int dist;

        Triple(int row, int col, int dist) {
            this.row = row;
            this.col = col;
            this.dist = dist;
        }
    }

    public ArrayList<ArrayList<Integer>> nearest(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> a = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                a.add(0);
            }
            ans.add(a);
        }
        boolean[][] visited = new boolean[n][m];
        Queue<Triple> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == 1) {
                    q.add(new Triple(i, j, 0));
                    visited[i][j] = true;
                }
            }
        }
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        while (q.size() > 0) {
            Triple front = q.remove();
            int row = front.row;
            int col = front.col;
            int dist = front.dist;

            ans.get(row).set(col, dist);
            for (int k = 0; k < 4; k++) {
                int nr = row + dr[k];
                int nc = col + dc[k];

                if (nr >= 0 && nc >= 0 && nr < n && nc < m && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    q.add(new Triple(nr, nc, dist + 1));
                }

            }
        }
        return ans;
    }
}
