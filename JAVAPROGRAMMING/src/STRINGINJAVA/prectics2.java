package STRINGINJAVA;
import java.util.Scanner;
public class prectics2 {
    public static int compareTo(String a, String b){
       int i=0;
       while(i<a.length() && i<b.length()){
           if(a.charAt(i)!=b.charAt(i)){
               return a.charAt(i)-b.charAt(i);
           }
           i++;
       }
    return a.length()-b.length();
    }
    static void main() {
        Scanner sc=new Scanner(System.in);

        String a;
        System.out.print("enter the 1st string: ");
        a=sc.nextLine();

        String b;
        System.out.print("enter the 2nd string : ");
        b=sc.nextLine();

        System.out.println(compareTo(a,b));


    }
}
