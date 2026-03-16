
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

    public static Rational add(Rational r1, Rational r2) {
        int new_numerator = r1.numerator * r2.denominator + r1.denominator * r2.numerator;
        int new_denominator = r1.denominator * r2.denominator;

        return new Rational(new_numerator, new_denominator);

    }

    public static Rational subtract(Rational r1, Rational r2) {
        int new_numerator = r1.numerator * r2.denominator - r1.denominator * r2.numerator;
        int new_denominator = r1.denominator * r2.denominator;

        return new Rational(new_numerator, new_denominator);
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

    @Override
    public String toString() {
        return this.numerator + "/" + this.denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Rational other = (Rational) obj;
        return this.numerator * other.denominator == this.denominator * other.numerator;
    }

}
