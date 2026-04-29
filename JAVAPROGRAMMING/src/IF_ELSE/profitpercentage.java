package IF_ELSE;
import java.util.Scanner;
public class profitpercentage {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double sp;
        System.out.print("enter the selling price: ");
        sp=sc.nextDouble();

        double cp;
        System.out.print("enter the cost price: ");
        cp=sc.nextDouble();

        if(sp>cp){
            System.out.println("profit percentage is: "+((sp-cp)/cp)*100);
        }
        else if(sp<cp){
            System.out.println("loss percentage is :  "+((cp-sp)/cp)*100);
        }
        else{
            System.out.println("no profit and no loss: ");
        }
    }
}
