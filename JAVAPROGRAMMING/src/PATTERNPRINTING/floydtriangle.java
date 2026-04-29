package PATTERNPRINTING;

import java.util.Scanner;

public class floydtriangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("enter the row: ");
        n = sc.nextInt();

        int m;
        System.out.print("enter the column : ");
        m = sc.nextInt();
        int a=1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(a + " ");
                a = a + 1;
            }
            System.out.print("\n");
        }
    }
}
