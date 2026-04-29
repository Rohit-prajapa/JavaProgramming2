package OOPSINJAVA;
import java.util.Scanner;
public class basic2 {
    public static class Student{
        String name;
        int roll_no;
        double cgpa;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        Student s1= new Student();
        System.out.println("enter the 1st student detail: ");
        s1.name=sc.next();
        s1.roll_no=sc.nextInt();
        s1.cgpa=sc.nextDouble();

        System.out.println(s1.name+" "+s1.cgpa+" "+s1.roll_no);

        System.out.println("enter the 2nd student details: ");
        Student s2= new Student();
        s2.name=sc.next();
        s2.roll_no=sc.nextInt();
        s2.cgpa=sc.nextDouble();

        System.out.println(s2.name+" "+s2.cgpa+" "+s2.roll_no);

    }
}
