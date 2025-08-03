//Program to add 2 complex number
import java.util.Scanner;

class Complexadd
{
  public static void main(String args[])
  {
     Complex C1 = new Complex(5,6);
     C1.display();
     Complex C2 = new Complex(4,-5);
     C2.display();
     
     Complex C3 = new Complex();
     C3 = C3.add(C1, C2);
     System.out.println("Sum of Complex Numbers is: ");
     C3.display();
     
  }

}

class Complex
{
  double real, img;
  Complex()
  { 
    this.real = 0.0;
    this.img = 0.0;
  }
  Complex(double real, double img)
  { 
    this.real = real;
    this.img = img;
  }
  Complex add(Complex C1, Complex C2)
  { 
    Complex sum = new Complex();
    sum.real = C1.real + C2.real;
    sum.img = C1.img + C2.img;
    return sum;
  }
  void display()
  {
       if(img>0)
       {
           System.out.println(real+"+ "+img+"i");
       }
       else
       {
           System.out.println(real+" "+img+"i");
       }
  }
}