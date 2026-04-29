package ARRAY2D;
import ARRAY2.Arraylist;

import java.util.ArrayList;
import java.util.Scanner;
public class Arraylist_2D {
    static void main() {
        ArrayList<Integer> a= new ArrayList<>();
        a.add(3);
        a.add(2);
        a.add(9);
        a.add(1);

        ArrayList<Integer> b= new ArrayList<>();
        b.add(31);
        b.add(12);
        b.add(7);

        ArrayList<Integer> c= new ArrayList<>();
        c.add(62);
        c.add(35);
        c.add(6);

        ArrayList<ArrayList<Integer>> arr  =new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);

//        System.out.println(arr);

        System.out.println(arr);
        System.out.println(arr.get(1).get(2));
        System.out.println(arr.get(0).set(2,20));
        System.out.println(arr);
        System.out.println(arr.get(1).add(78));
        System.out.println(arr);
    }
}
