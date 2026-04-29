package DYNAMNICPROGRAMMING;

public class CountSquareSubMatrix {
    public int countSquares(int n, int m, int arr[][]) {
        int count=0;
        for(int j=0; j<m; j++){
            count+=arr[0][j];
        }
        for(int i=0; i<n; i++){
            count+=arr[i][0];
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(arr[i][j]==1){
                    arr[i][j]=1+Math.min(arr[i-1][j],Math.min(arr[i][j-1],arr[i-1][j-1]));
                }
                count+=arr[i][j];
            }
        }
        return count;
    }
}
