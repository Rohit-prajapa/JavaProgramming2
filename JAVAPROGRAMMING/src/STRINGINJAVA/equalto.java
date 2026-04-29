package STRINGINJAVA;
import java.util.Scanner;
public class equalto {
    static void main() {
        String s1="rohit";
        String s2="rohit";
        System.out.println(s1==s2);

        String s3= new String("rohit");
        String s4=new String("rohit");
        System.out.println(s1.equals(s2)); // character wise check ho rha h

        System.out.println(s3==s4); // return false compare  location wise ho rha h
    }
}
