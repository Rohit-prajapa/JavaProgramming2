package IF_ELSE;
import java.util.Scanner;
public class quradrent {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the 1st number: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number: ");
        b=sc.nextInt();

        if(a>0 && b>0){
            System.out.println("it is lies on 1st quradrent: ");
        }
        else if(a<0 && b>0){
            System.out.println("it is lies on 2nd quardrent: ");
        }
        else if(a<0 && b<0){
            System.out.println("it is lies on 3rd qurdrent : ");
        }
        else{
            System.out.println("it is lies on 4th quardrent: ");
        }
    }
}
