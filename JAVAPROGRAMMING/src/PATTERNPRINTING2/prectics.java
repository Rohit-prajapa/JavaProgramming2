package PATTERNPRINTING2;
import java.util.Scanner;
public class prectics {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n = sc.nextInt();

        for (int j = 1; j <= n; j++) {
            System.out.print("a ");
        }
        System.out.println();
        for (int i = 2; i <= n; i++) {
            char ch = (char) ('A' + (i - 2));  // B, C, D...
            for (int j = 1; j <= n; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
}
