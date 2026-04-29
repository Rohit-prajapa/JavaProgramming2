package BACKTACKING;

import java.util.ArrayList;

public class KnightTour {
    static boolean flag;
    public ArrayList<ArrayList<Integer>> knightTour(int n) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0; i<n; i++){
            ArrayList<Integer> a= new ArrayList<>();
            for(int j=0; j<n; j++){
                a.add(-1);
            }
        }
        flag=false;
        Tour(0,0,0,ans);
        if(!flag){
            ans=new ArrayList<>();
            ArrayList<Integer> b= new ArrayList<>();
            b.add(-1);
            ans.add(b);
        }
        return ans;
    }
    private void Tour(int num, int row, int col, ArrayList<ArrayList<Integer>> ans) {
        int n=ans.size();
        if(row<0 || col<0 || row>=n || col>=n) return;
        ans.get(row).set(col,num);
        if(num==n*(n-1)){
            flag=true;
            return;
        }
        // up left
       Tour(num+1,row-2,col-1,ans);
        // up right
       Tour(num+1,row-2,col+1,ans);
        // down left
        Tour(num+1,row+2,col-1,ans);
        // down right
        Tour(num+1,row+2,col+1,ans);
        // right up
        Tour(num+1,row-1,col+2,ans);
        // right down
          Tour(num+1,row+1,col+2,ans);
        // left up
         Tour(num+1,row-1,col-2,ans);
        // left down
         Tour(num+1,row+1,col-2,ans);
        if(!flag) ans.get(row).set(col,-1);
    }
}
