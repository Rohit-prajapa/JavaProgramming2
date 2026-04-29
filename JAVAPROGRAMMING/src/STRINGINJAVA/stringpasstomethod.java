package STRINGINJAVA;
import java.util.Scanner;
public class stringpasstomethod {
    public static void change(String str){
        str="mohit";
    }
    static void main() {
        String str="rohit";
        System.out.println(str+" ");
        change(str);
        System.out.print(str+" ");
    }
}
