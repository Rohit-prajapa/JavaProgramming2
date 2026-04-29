package STRINGINJAVA;
import java.util.Scanner;
public class stringtochararray {
    static void main() {
        String str="rohit";
        char[] arr=str.toCharArray();
        for(char ch: arr){
            System.out.print(ch+" ");
        }
    }
}
