package OOPSINJAVA;
class Fraction{
    int num;
    int den;
    Fraction(int num, int den){
        this.num=num;
        this.den=den;
        simplify();
    }
    void add(Fraction z){
        this.num=num*z.den+den*z.num;
        this.den=den*z.den;
        simplify();
    }
    void sub(Fraction z){
        this.num=num*z.den-den*z.num;
        this.den=den*z.den;
        simplify();
    }
    void mul(Fraction z){
        this.num=num*z.num;
        this.den=den*z.den;
        simplify();
    }
    void div(Fraction z){
        this.num=num*z.den;
        this.den=den*z.num;
        simplify();
    }

    void simplify(){
        boolean flag=(num*den<0)? true: false;
        num=Math.abs(num);
        den=Math.abs(den);
        int a=num;
        int b=den;
        while(b>0){
            int rem=a%b;
            a=b;
            b=rem;
        }
        int gcd=a;
        num=num/gcd;
        den=den/gcd;
        if(flag) num=-num;
    }

    void print(){
        System.out.println(num+"/"+den);
    }
}
public class Fractionclass {
    static void main() {
    Fraction f1=new Fraction(4,5);
    Fraction f2=new Fraction(2,3);
     f1.print();
     f2.print();

     f1.add(f2);
     f1.print();
     f2.print();

     f1.sub(f2);
     f1.print();
     f2.print();

        f1.mul(f2);
        f1.print();
        f2.print();

        f1.div(f2);
        f1.print();
        f2.print();

        Fraction f3=new Fraction(50,-100);
        f3.print();
    }
}
