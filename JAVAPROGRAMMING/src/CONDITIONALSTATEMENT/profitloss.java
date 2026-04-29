package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class profitloss {
    static void main() {
      Scanner sc=new Scanner(System.in);
        int sp;
        System.out.print("enter the selling price: ");
        sp=sc.nextInt();

        int cp;
        System.out.print("enter the cost price : ");
        cp=sc.nextInt();

        if(sp>cp){
            System.out.println("profit: " +(sp-cp));
        }
       else if(sp<cp){
            System.out.println("loss: " +(cp-sp));
        }
        else{
            System.out.println("no profit no loss");
        }

    }
}
