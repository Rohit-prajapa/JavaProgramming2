package OOPSINJAVA;

 class Student{
    String name;
    private int roll_no;
    double cgpa;
private void print(){
        System.out.println(name+" "+cgpa+" "+roll_no);
    }
   public void print1(){
       System.out.println(name+" "+cgpa+" "+roll_no);
   }
}
public class PrivateKeyword {
    static void main() {
        Student s1=new Student();
        s1.print1();
       s1.cgpa=8.9;
       s1.name="rohit";
       s1.print1();

    }
}
