package RECURSION;
import java.util.Scanner;
public class TowerofHonai {
    public static void honai(int n, char a, char b, char c){
        if(n==0) return;
        honai(n-1,a,c,b);  // n-1 A to B jana hai via c
        System.out.println(a+" "+c);  // n A to C direct
        honai(n-1,b,a,c);  // n-1 B to c jayega via A
    }
    static void main() {
        honai(3,'A','B','C');
    }
}
