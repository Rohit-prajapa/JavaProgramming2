package RECURSION;
import java.util.Scanner;
public class functioncallinitself {
    public static void print(int n){
        if(n==10) return;
        System.out.println("how are you??");
        print(n+1);
    }
    static void main() {
        System.out.println("rohit");
        print(1);
    }
}
