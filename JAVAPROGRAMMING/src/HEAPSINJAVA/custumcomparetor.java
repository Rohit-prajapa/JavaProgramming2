package HEAPSINJAVA;

import java.util.Arrays;

class Student implements Comparable<Student>{
    String name;
    int roll_no;
    double cgpa;
    Student(String name,int roll_no, double cgpa){
        this.name=name;
        this.cgpa=cgpa;
        this.roll_no=roll_no;
    }
    public int compareTo(Student s){
        return Double.compare(this.cgpa, s.cgpa);
    }
}
public class custumcomparetor {
    static void main() {
     Student s1=new Student("rohit",40,8.77);
     Student s2=new Student("satyam",45,9.6);
     Student s3=new Student("rituraj",56,8.55);
     Student s4=new Student("abhishek",89,9.33);
     Student [] arr={s1,s2,s3,s4};
        Arrays.sort(arr);
     for(Student s:arr){
         System.out.print(s.name+" ");
         System.out.print(s.cgpa+" " );
         System.out.print(s.roll_no+" ");
     }

    }
}
