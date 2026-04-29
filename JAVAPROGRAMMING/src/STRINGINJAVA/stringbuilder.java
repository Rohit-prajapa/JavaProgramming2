package STRINGINJAVA;
import java.util.ArrayList;
import java.util.Scanner;
public class stringbuilder {
    static void main() {
      StringBuilder str= new StringBuilder();
      System.out.println(str.length()+" "+ str.capacity());
       str.append("prajapati");
       System.out.print(str+" ");
       System.out.println(str.length()+" "+ str.capacity());
       str.setCharAt(0,'P');
        System.out.println(str+" ");
    }
}
