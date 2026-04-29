package OOPSINJAVA;
class Pokemon{
    int power;
    String type;

    Pokemon(int power, String type){
        this.power=power;
        this.type=type;
    }
    Pokemon(){

    }

void print(){
    System.out.println(power+" "+type);
}
}
class LagendaryPokemon extends Pokemon{// child class single inheritance
    String ability;
}
public class inheritance {
    static void main() {
        LagendaryPokemon mewto=new LagendaryPokemon();
        mewto.ability="pressure";
        Pokemon pikachu= new Pokemon();

    }
}
