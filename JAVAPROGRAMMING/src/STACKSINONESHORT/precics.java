package STACKSINONESHORT;
import java.util.Scanner;
public class precics {
   public static void main() {
        Scanner sc = new Scanner(System.in);

        // take input as string to extract digits easily
        String n = sc.next();

        int len = n.length();
        int[] digits = new int[len];
        int max = 0;

        // convert chars to digits & find max
        for (int i = 0; i < len; i++) {
            digits[i] = n.charAt(i) - '0';
            max = Math.max(max, digits[i]);
        }

        // print pattern
         for (int row = 1; row <= max; row++){
            for (int col = 0; col < len; col++) {
                if (digits[col] >= row) {
                    System.out.print("X ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
