package PATTERNPRINTING2;
import java.util.Scanner;
public class pattern {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int center = n / 2 + 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {

                int top = i;
                int left = j;
                int bottom = n - i + 1;
                int right = n - j + 1;

                int minDist = Math.min(Math.min(top, bottom), Math.min(left, right));

                System.out.print(minDist + " ");
            }
            System.out.println();
        }
    }
}

