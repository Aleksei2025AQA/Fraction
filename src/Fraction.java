public class Fraction {
    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator <= 0) {
            throw new IllegalArgumentException("Знаменатель должен быть положительным числом!");
        }

        int gcd = findGCD(Math.abs(numerator), denominator);

        this.numerator = numerator / gcd;
        this.denominator = denominator / gcd;
    }

    public Fraction(int number) {
        this(number, 1);
    }

    public Fraction sum(Fraction other) {
        int commonDenominator = this.denominator * other.denominator;

        int newNumerator1 = this.numerator * other.denominator;
        int newNumerator2 = other.numerator * this.denominator;

        int resultNumerator = newNumerator1 + newNumerator2;

        return new Fraction(resultNumerator, commonDenominator);
    }

    public Fraction sum(int number) {
        Fraction other = new Fraction(number);
        return this.sum(other);
    }

    public Fraction minus(Fraction other) {
        int commonDenominator = this.denominator * other.denominator;
        int newNumerator1 = this.numerator * other.denominator;
        int newNumerator2 = other.numerator * this.denominator;
        int resultNumerator = newNumerator1 - newNumerator2;

        return new Fraction(resultNumerator, commonDenominator);
    }

    public Fraction minus(int number) {
        Fraction other = new Fraction(number);
        return this.minus(other);
    }

    private int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }
}
