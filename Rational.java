
public class Rational {

    private int numerator;
    private int denominator;

    public Rational(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public Rational(int numerator) {
        this.numerator = numerator;
        this.denominator = 1;
    }

    public Rational() {
        this.numerator = 0;
        this.denominator = 1;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public int gcd(int numerator, int denominator) {
        int mod = 1;
        while (mod != 0) {
            mod = numerator % denominator;
            numerator = denominator;
            denominator = mod;
        }

        return numerator;
    }

    public void normalize() {
        if (this.denominator < 0) {
            this.denominator *= -1;
            this.numerator *= -1;
        }

        int mod = gcd(numerator, denominator);

        this.numerator /= mod;
        this.denominator /= mod;
    }

    public static Rational add(Rational r1, Rational r2) {
        int new_numerator = r1.numerator * r2.denominator + r1.denominator * r2.numerator;
        int new_denominator = r1.denominator * r2.denominator;

        Rational result = new Rational(new_numerator, new_denominator);
        result.normalize();
        return result;

    }

    public static Rational subtract(Rational r1, Rational r2) {
        int new_numerator = r1.numerator * r2.denominator - r1.denominator * r2.numerator;
        int new_denominator = r1.denominator * r2.denominator;

        Rational result = new Rational(new_numerator, new_denominator);
        result.normalize();
        return result;
    }

    @Override
    public String toString() {
        return this.numerator + "/" + this.denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || !(obj instanceof Rational)) {
            return false;
        }

        Rational other = (Rational) obj;
        return this.numerator == other.numerator && this.denominator == other.denominator;
    }

    public void add(Rational r) {
        this.numerator += r.numerator;
        this.denominator += r.denominator;
        this.normalize();
    }

    public void subtract(Rational r) {
        this.numerator -= r.numerator;
        this.denominator -= r.denominator;
        this.normalize();
    }

}

class Main {

    public static void main(String[] args) {
        Rational x = new Rational(1, 2);
        Rational y = new Rational(5);
        Rational z = new Rational();

        System.out.println(x.toString());
        System.out.println(y.toString());
        System.out.println(z.toString());

        System.out.println(Rational.add(x, y));
        System.out.println(Rational.subtract(y,x));

        System.out.println(x.equals(z));
        z.setNumerator(1);
        z.setDenominator(2);
        
        System.out.println(x.equals(z));

        
    }
}
