package ARRAY2D;

public class prectics {
    static void main() {
        int[][] arr={{16,45,98},{45,87,90},{24,65,98}};
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
