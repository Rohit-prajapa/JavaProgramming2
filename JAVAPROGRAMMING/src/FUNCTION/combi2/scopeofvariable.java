package FUNCTION.combi2;

public class scopeofvariable {
    static int i;  // act as a global
    static void main() {
         i=16;
        System.out.println(i);
        fun();
    }
    public static void fun(){
        i=30;
        System.out.println(i);
    }


}
