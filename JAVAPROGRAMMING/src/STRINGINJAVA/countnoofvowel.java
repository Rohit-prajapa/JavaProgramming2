package STRINGINJAVA;
import java.util.Scanner;
public class countnoofvowel {
    static void main() {
       Scanner sc=new Scanner(System.in);
       String str;
        System.out.println(" enter the string: ");
        str=sc.nextLine();
        int count=0;
        for(int i=0; i<str.length(); i++){
          char ch=str.charAt(i);
          if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
              count++;
          }
        }
        System.out.println("number of vowel in given string is :"+count);

    }
}
