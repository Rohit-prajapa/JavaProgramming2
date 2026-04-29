package OOPSINJAVA;
class Cricketer{
    static String country="New Zealand";
    int runs;
    String name;
    double avg;
}
public class finalandstatic {
    static void main() {
        Cricketer c1=new Cricketer();
        System.out.println(c1.country);
        Cricketer c2=new Cricketer();
        c1.country="india";
        System.out.println(c2.country);
        System.out.println(c1.country);
    }
}
