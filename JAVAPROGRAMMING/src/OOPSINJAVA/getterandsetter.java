package OOPSINJAVA;
class Students{
    String name;
    private int roll_no;
    double cgpa;
     void print(){ // this is know as getter
        System.out.println(name+" "+cgpa+" "+roll_no);
    }
   int getRno(){  // this is know as getter int return type me rkhate hai
         return roll_no;
   }
   void Setrno(int x){
         roll_no=x;
   }
}

public class getterandsetter {
    static void main() {
        Students s1=new Students();
        s1.print();
        s1.cgpa=8.9;
        s1.name="rohit";
        System.out.println(s1.getRno());
        s1.Setrno(45);
        System.out.println(s1.getRno());
    }
}
