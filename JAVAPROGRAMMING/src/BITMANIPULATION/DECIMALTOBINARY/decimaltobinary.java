package BITMANIPULATION.DECIMALTOBINARY;

import java.util.Scanner;

public class decimaltobinary {

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.println("Enter the decimal number: ");
        n = sc.nextInt();

        System.out.print("Binary: ");

        for(int i = 31; i >= 0; i--){
            int bit = (n >> i) & 1;
            System.out.print(bit);
        }

        sc.close();
    }
}