package PATTERNPRINTING;
import java.util.Scanner;

public class prectics4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        int product = 1;

        while (n > 0) {
            int ld = n % 10;

            if (ld != 0) {        // multiply only if digit is not 0
                product *= ld;
            }

            n = n / 10;           // MUST be outside the if-block
        }

        System.out.println("The product of digits is: " + product);
    }
}

