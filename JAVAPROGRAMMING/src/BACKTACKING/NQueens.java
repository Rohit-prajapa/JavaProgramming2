package BACKTACKING;

public class NQueens {
    static void main() {
        int n=8;
        char[][] chessboard=new char[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                chessboard[i][j]='X';
            }
        }
        nQueen(0,chessboard);
    }

    private static void nQueen(int row, char[][] chessboard) {
        int n=chessboard.length;
        if(row==n){
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    System.out.print(chessboard[i][j]+" ");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        for(int col=0; col<n; col++){
            if(QueenCanBePlaced(row,col,chessboard)){
                chessboard[row][col]='Q';
                nQueen(row+1,chessboard);
                chessboard[row][col]='X';
            }
        }
    }

    private static boolean QueenCanBePlaced(int row, int col, char[][] chessboard) {
        int n=chessboard.length;
        // check col
        int i=row-1;
        while(i>=0){
            if(chessboard[i][col]=='Q') return false;
            i--;
        }
        // check left diagonal
        i=row-1;
        int j=col-1;
        while(i>=0 && j>=0){
            if(chessboard[i][j]=='Q') return false;
            i--;
            j--;
        }

        // check right diagonal
        i=row-1;
        j=col+1;
        while(i>=0 && j<n){
            if(chessboard[i][j]=='Q') return false;
            i--;
            j++;
        }
        return true;
    }
}
