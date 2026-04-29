package OOPSINJAVA;

import java.io.StringReader;

public class constructor2 {
    public static class Car{
        int price;
        String name;
        Car(){

        }
        Car(int price, String name){
            this.price=price;
            this.name=name;
        }
        Car( String s, int x){
            price=x;
            name=s;
        }
        void print(){
            System.out.println(price+" "+name);
        }
    }
    static void main() {
        Car c1= new Car(1250000,"kia sonet");
        c1.print();
        Car c2= new Car("honda city",4000000);
        c2.print();

        Car c3=new Car();
        c3.name="alto ";
    }
}
