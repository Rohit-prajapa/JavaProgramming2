package STRINGINJAVA;
import java.util.Scanner;
public class printallsubstring {
    static void main() {
        String str="mritunjay";
        int n=str.length();
        for(int i=0; i<n; i++){
            for(int j=i+1; j<=n; j++){
                System.out.print(str.substring(i,j)+" ");
            }
        }
    }
}
