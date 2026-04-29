package PATTERNPRINTING;
import java.util.Scanner;
public class oand1triangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("enter the row: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0){
                    System.out.print("1 ");
                }
                else {
                    System.out.print("0 ");
                }
                }
            System.out.println();
            }
        }
    }

