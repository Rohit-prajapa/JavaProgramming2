package RECURSION;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class SUBSET2 {
    public static void subset(String ans, String s, int idx,List<String> List){
        if(idx==s.length()){
            if(ans.length()!=0) List.add(ans);
            return;
        }
        char ch=s.charAt(idx);
        subset(ans+ch,s,idx+1,List); // this is pick up concept
        subset(ans,s,idx+1,List);

    }
    static void main() {
        String s="abcd";

        List<String> List=new ArrayList<>();
        subset("",s,0,List);
        System.out.print(List+" ");

    }
}
