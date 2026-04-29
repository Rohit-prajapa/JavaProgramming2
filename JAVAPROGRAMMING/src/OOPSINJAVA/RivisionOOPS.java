package OOPSINJAVA;
class Pokeman{
    private int power;
    String type;
    Pokeman(){
    }
    Pokeman(int power, String type){
        this.power=power;
        this.type=type;
    }
    int getPower(){
        return power;
    }
    void print(){
        System.out.println(power+" "+type);
    }
}
public class RivisionOOPS {

    static void main() {
        Pokeman p1= new Pokeman(70,"electric");
        p1.print();
        System.out.println(p1.getPower());

        final int x=90;

    }
}




// p1.attack=50;
//        p1.defence=90;
//        p1.name="pikachu";
//
//        Pokeman p2= new Pokeman();
//        p2.attack=80;
//        p2.defence=56;
//        p2.name="charizard";
//
//        Pokeman p3=p1; // here p3 is shallo copy of p1
//        p3.attack=98;
//        System.out.println(p1.attack);