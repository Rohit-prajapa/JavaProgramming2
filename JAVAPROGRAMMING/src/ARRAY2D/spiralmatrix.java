package ARRAY2D;
import java.util.ArrayList;
import java.util.Scanner;
public class spiralmatrix {
    static void main() {

    }
    public ArrayList<Integer> spirallyTraverse(int[][] arr) {
      ArrayList<Integer> ans= new ArrayList<>();
      int m=arr.length, n=arr[0].length;
      int firstrow=0, lastrow=m-1, firstcolumn=0, lastcolumn=n-1;
      while((firstrow<=lastrow )&& (firstcolumn<=lastcolumn)){
          // right
          for(int j=firstcolumn; j<=lastcolumn; j++){
              ans.add(arr[firstrow][j]);
          }
          firstrow++;
          if(firstrow>lastrow || firstcolumn>lastcolumn) break;
          // down
          for(int i=firstrow; i<=lastrow; i++){
              ans.add(arr[i][lastcolumn]);
          }
          lastcolumn--;
          if(firstrow>lastrow || firstcolumn>lastcolumn) break;
          // left
          for(int j=lastcolumn; j>=firstcolumn; j--){
              ans.add(arr[lastrow][j]);
          }
          lastrow--;
          if(firstrow>lastrow || firstcolumn>lastcolumn) break;
          // downword
          for(int i=lastrow; i<=firstrow; i--){
              ans.add(arr[i][firstcolumn]);
          }
          firstcolumn++;
      }
      return ans;
    }
}
