package BITMANIPULATION.DECIMALTOBINARY;

import java.util.Scanner;

public class swaptwoNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int a;
        System.out.println("enter the first number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number: ");
        b=sc.nextInt();

        System.out.println(a+" "+b);
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println(a+" "+b);
    }
}
