package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class age {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int ram;
        System.out.println("enter the age of ram : ");
        ram=sc.nextByte();

        int shyam;
        System.out.println("enter the age of shyam: ");
        shyam=sc.nextByte();

        int ajay;
        System.out.println("enter the age of ajay: ");
        ajay=sc.nextByte();

        if(ram> shyam && ram>ajay){
            System.out.println(ram+"is younger : ");
        }
        else if (shyam>ram && shyam>ajay){
            System.out.println(shyam+" shyam is younger : ");
        }
        else{
            System.out.println("ajay is younger : ");
        }
    }
}
