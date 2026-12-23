package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

    private static final int ZERO_POLYNOMIAL_LEN = 1;

    private double[] coefficients;

    /*
	 * Creates the zero polynomial: p(x) = 0 for every x.
     */
    public Polynomial() {
        coefficients = new double[ZERO_POLYNOMIAL_LEN];
    }

    /*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
     */
    public Polynomial(double[] coefficients) {
        this.coefficients = Arrays.copyOf(coefficients, coefficients.length);
    }

    /*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
     */
    public int getDegree() {
        for (int i = coefficients.length - 1; i >= 0; i--) {
            if (coefficients[i] != 0.0) {
                return i;
            }
        }
        return 0;
    }

    /*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
     */
    public double getCoefficient(int n) {
        return n > coefficients.length - 1 ? 0.0 : coefficients[n];
    }

    /*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
     */
    public void setCoefficient(int n, double c) {
        if (n > coefficients.length - 1) {
            if (c == 0.0) {
                return;
            }
            double[] newCoefficients = Arrays.copyOf(coefficients, n + 1);
            newCoefficients[n] = c;
            coefficients = newCoefficients;
        } else {
            coefficients[n] = c;
        }
    }

    /*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
     */
    public Polynomial adds(Polynomial polynomial) {
        if (polynomial == null) {
            return new Polynomial(coefficients);
        }

        int sumPolynomialLen = Math.max(coefficients.length, polynomial.coefficients.length);
        double[] sumCoefficients = new double[sumPolynomialLen];
        for (int i = 0; i < sumPolynomialLen; i++) {
            sumCoefficients[i] = getCoefficient(i) + polynomial.getCoefficient(i);
        }
        return new Polynomial(sumCoefficients);
    }

    /*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
     */
    public Polynomial multiply(double a) {
        if (a == 0.0 || coefficients.length == 0) {
            return new Polynomial();
        }

        double[] productCoefficients = new double[coefficients.length];
        for (int i = 0; i < coefficients.length; i++) {
            productCoefficients[i] = getCoefficient(i) * a;
        }
        return new Polynomial(productCoefficients);
    }

    /*
	 * Returns the value of this polynomial for the given x.
     */
    public double computePolynomial(double x) {
        double result = 0.0;
        for (int i = 0; i < coefficients.length; i++) {
            result += getCoefficient(i) * Math.pow(x, i);
        }
        return result;
    }

    /*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
     */
    public Polynomial getFirstDerivation() {
        if (coefficients.length <= 1) {
            return new Polynomial();
        }

        double[] firstDerivationCoefficients = new double[coefficients.length - 1];
        for (int i = 1; i < coefficients.length; i++) {
            firstDerivationCoefficients[i - 1] = getCoefficient(i) * i;
        }
        return new Polynomial(firstDerivationCoefficients);
    }

    /*
	 * Returns true if and only if x is an extxremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
     */
    public boolean isExtrema(double x) {
        Polynomial firstDerivation = getFirstDerivation();

        if (firstDerivation.computePolynomial(x) == 0.0) {
            Polynomial secondDerivation = firstDerivation.getFirstDerivation();
            if (secondDerivation.computePolynomial(x) != 0.0) {
                return true;
            }
        }
        return false;
    }
}
