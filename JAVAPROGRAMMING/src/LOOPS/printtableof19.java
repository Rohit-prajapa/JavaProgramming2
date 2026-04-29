package LOOPS;
import java.util.Scanner;
public class printtableof19 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        for(int i=1; i<=190; i++){
            if(i%19==0){
                System.out.println(i+" ");
            }

        }
        System.out.println(" ");
    }
}
