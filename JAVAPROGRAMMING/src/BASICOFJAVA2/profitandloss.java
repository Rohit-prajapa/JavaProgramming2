package BASICOFJAVA2;
import java.util.Scanner;
public class profitandloss {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int sp;
        System.out.print("enter the selling price: ");
        sp=sc.nextInt();

        int cp;
        System.out.print("enter the cost price: ");
        cp=sc.nextInt();

        if(sp>cp){
            System.out.print("profit "+(sp-cp));
        }
        else if(sp<cp){
            System.out.print("loss "+(cp-sp));
        }
        else{
            System.out.println("no profit and no loss ");
        }
    }
}
