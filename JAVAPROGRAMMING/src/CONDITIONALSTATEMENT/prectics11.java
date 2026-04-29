package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class prectics11 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int ram;
        System.out.println("enter the ram age: ");
        ram=sc.nextByte();

        int shyam;
        System.out.println("enter the shyam age: ");
        shyam=sc.nextByte();

        int ajay;
        System.out.println("enter the ajay age: ");
        ajay=sc.nextByte();

        if(ram>shyam){
            if(ram>ajay){
                System.out.println("ram is younger :");
            }
            else{
                System.out.println("shyam is younger: ");
            }
        }
        else{
            if(shyam>ajay){
                System.out.println("shyam is younger: ");
            }
            else{
                System.out.println("ajay is younger : ");
            }

        }
    }
}
