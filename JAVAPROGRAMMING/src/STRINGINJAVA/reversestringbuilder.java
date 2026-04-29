package STRINGINJAVA;
import java.util.Scanner;
public class reversestringbuilder {
    static void main() {
//        String s="rohit";
//        StringBuilder str=new StringBuilder(s);
////        str.reverse();
//        str.deleteCharAt(0);
//        System.out.println(str+" ");
//        str.insert(0,'r');
//        System.out.println(str+" ");
//        str.delete(1,5);
//        System.out.println(str+" ");

        String s="rohit";
        StringBuilder str=new StringBuilder(s);
        str.reverse();
        s=str.toString();
        System.out.println(s+" ");
    }
}


//  int i=0, j=str.length()-1;
//        while(i<=j){
//            char temp1=str.charAt(i);
//            char temp2=str.charAt(j);
//            str.setCharAt(i,temp2);
//            str.setCharAt(j,temp1);
//            i++;
//            j--;
//        }
