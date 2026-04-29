package OOPSINJAVA;
import java.util.Scanner;

import static ARRAY2.passingarraytomethod.change;

public class passingclassestomethod {
    public static class Car{
        String name;
        int seat;
        double length;
        int torque;
        String type;

        void print(){
            System.out.println(name+" "+seat+" "+length+" "+torque+" "+type);
        }
    }
    static void main() {
        Car c1=new Car();
        c1.length=3.99;
        c1.name="kia sonet";
        c1.type="suv";
        c1.seat=5;
        c1.torque=178;

//        System.out.println(c1.length+" "+c1.torque+" "+c1.seat+" "+c1.type+" "+c1.name);
        change(c1);
        System.out.println(c1.seat);
        c1.print();
    }
    public static void change(Car c1){
        c1.seat=6;
    }
}
