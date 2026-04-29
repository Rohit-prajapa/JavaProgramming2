package OOPSINJAVA;

public class polymorphism {
    public static class Dog{
        void speak(){
            System.out.println("bhau bhau: ");
        }
    }
    public static class  Cat{
        void speak(){
            System.out.println("mau mau: ");
        }
    }
    public static class Lion{
        void speak(){
            System.out.println("Grrrrr: ");
        }
    }
    public static class Pikachu{
        void speak(){
            System.out.println("peak peak: ");
        }
    }
    public static class Human{
        void speak(){
            System.out.println("hello: ");
        }
    }
    static void main() {
        Human h= new Human();
        Pikachu p= new Pikachu();
        Dog d=new Dog();
        Cat c=new Cat();
        Lion l= new Lion();

        h.speak();
        d.speak();
        l.speak();
        c.speak();
        p.speak();
    }
}
