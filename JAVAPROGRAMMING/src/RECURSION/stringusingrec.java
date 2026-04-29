package RECURSION;
import java.util.ArrayList;
import java.util.Scanner;
public class stringusingrec {
//    public static void change(String s){
//        s="rahul";
//    }
    public static void change2( ArrayList<String> ans){
        ans.add("deep");
    }
    static void main() {
//        String s="rohit";
//        change(s);
//        System.out.println(s);
        String[] arr={"rahul","rohit","ritu","saurav","preet"};
//        for(int i=0; i<arr.length; i++){
//            System.out.print(arr[i]+" ");
//        }
        ArrayList<String> ans=new ArrayList<>();
        ans.add("riya");
        ans.add("vivek");
        ans.add("saurav");
        ans.add("ajay");
        ans.add("vijay");
        System.out.println(ans);
        change2(ans);
        System.out.println(ans);
    }
}
