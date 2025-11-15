public class ComplexNumber {
    public double real;
    public double imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public void setValue(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public void setValue(ComplexNumber a) {
        this.real = a.real;
        this.imaginary = a.imaginary;
    }

    public void sum(ComplexNumber b) {
        real += b.real;
        imaginary += b.imaginary;
    }

    public void square() {
        double a = real;
        double b = imaginary;
        real = a*a - b*b;
        imaginary = 2*a*b;
    }

    public double module() {
        return Math.sqrt(real*real + imaginary*imaginary);
    }


    public void print() {
        if(imaginary >= 0) {
            System.out.println(real + " + " + imaginary + "i");
        }
        else {
            System.out.println(real + " - " + -imaginary + "i");
        }

    }

    public void print(String str) {
        if(imaginary >= 0) {
            System.out.println(str + real + " + " + imaginary + "i");
        }
        else {
            System.out.println(str + real + " - " + -imaginary + "i");
        }
    }
}
