package OOPSINJAVA;
import java.util.Scanner;
public class UserDefinedDataType {
    public static class Student{
        String name;
        int roll_no;
        double cgpa;
        void print(){
            System.out.println(name+" "+roll_no+" "+cgpa);
        }
    }
    static void main() {
      Student s1=new Student();
      s1.name="rohit";
      s1.cgpa=8.66;
      s1.roll_no=38;

        Student s2=new Student();
        s2.name="rahul";
        s2.cgpa=9.4;
        s2.roll_no=76;

//        System.out.println(s1.name+" "+s1.cgpa+" "+s1.roll_no);
//        System.out.println(s2.name+" "+s2.cgpa+" "+s2.roll_no);
        Student s3= new Student();
        s3.name="satyam";
        s3.roll_no=67;
        s3.cgpa=9.1;

        s1.print();
        s2.print();
        s3.print();
    }
}
