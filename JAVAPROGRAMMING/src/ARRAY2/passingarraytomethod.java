package ARRAY2;
import java.util.Scanner;
public class passingarraytomethod {
    public static void change(int[] arr){
        arr[2]=99;
    }
    static void main() {
       int[] arr={10,20,56,89,90};
        change(arr);
        System.out.println(arr[2]);
    }
}
