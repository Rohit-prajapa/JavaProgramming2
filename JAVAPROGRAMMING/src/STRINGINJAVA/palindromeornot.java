package STRINGINJAVA;
import java.util.Scanner;
public class palindromeornot {
    public static boolean ispalindrome(String str){
        int i=0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        String str;
        System.out.println("enter the string: ");
        str=sc.nextLine();
        System.out.println(ispalindrome(str));
    }
}
