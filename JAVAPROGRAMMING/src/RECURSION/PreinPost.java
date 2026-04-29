package RECURSION;
import java.util.Scanner;
public class PreinPost {
    public static void pip(int n){
        if(n==0) return;
        System.out.print("pre: "+n+" "); // pre
        pip(n-1);
        System.out.print("in:"+n+" ");// in
        pip(n-1);
        System.out.print("post:"+n+" ");// post
    }
    static void main() {
        pip(2);
    }
}
//3 2 1 1 1 2 1 1 1 2 3 2 1 1 1 2 1 1 1 2 3