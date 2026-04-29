package OOPSINJAVA;
class Complex{
    double x;
    double y;
    Complex(double x, double y ){
        this.x=x;
       this.y=y;
    }
    void print(){
        if(y>=0) System.out.println(x+" + "+y+"i");
        else System.out.println(x+" - "+(-y)+"i");
    }
    void add(Complex z2){
        this.x+=z2.x;
        this.y+=z2.y;
    }
    void multiply(Complex z){
       x=x*z.x-y*z.y;
       y=x*z.y+y*z.x;
    }
    void divide(Complex z){
        x=(x*z.x+y*z.y)/((z.x*z.x)+(z.y*z.y));
        y=(y*z.x-x*z.y)/((z.x*z.x)+(z.y*z.y));
    }
}
public class complexnumberclass {
    static void main() {
       Complex z1=new Complex(2,-5);
        Complex z2=new Complex(3,4);
        z1.print();
        z2.print();

        z1.add(z2);

        z1.print();
        z2.print();

        z2.multiply(z1);
        z1.print();
        z2.print();

        z2.divide(z1);
        z1.print();
        z2.print();
    }
}
