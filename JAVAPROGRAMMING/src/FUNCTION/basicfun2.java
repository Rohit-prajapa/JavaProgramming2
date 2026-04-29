package FUNCTION;
import java.util.Scanner;
public class basicfun2 {
   public static void fun1(){
        for(int i=1; i<=10; i++){
            System.out.print(i+" ");
        }
        System.out.println();
        fun2();
    }
   public static void main(String[] args) {
        System.out.println("rohit: ");
       fun1();
        System.out.println("rahul: ");
    }
    public static void fun2(){
        System.out.println("kaisa h bhai");
        fun3();
    }
    public static void fun3(){
        System.out.println("i am a b.tech 3rd year student at mit adt university in pune maharastra");
    }
}
