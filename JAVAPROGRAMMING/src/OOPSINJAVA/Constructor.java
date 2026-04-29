package OOPSINJAVA;

public class Constructor {
    public static  class Car{
        String name; // null
        int seat;// 0
        double length; //
        Car(){ // default constructor always runs

        }// 0.0
        Car(int x, String s, double d){ // know as degault constructor
            seat=x;
            length=d;
            name=s;
        }
        void print(){
            System.out.println(seat+" "+length+" "+name);
        }
    }
    static void main() {
        Car c1=new Car(5,"kia sonet",3.99);
        c1.print();

        Car c2=new Car(8,"kia sonet",6.99);
        c2.print();

        Car c3=new Car();
        c3.name="honda city";


    }
}
