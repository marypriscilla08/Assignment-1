import java.util.*;

import static java.lang.Math.pow;

public class Polynomial {

    ArrayList <Double> polynomial = new ArrayList<Double>();

    //Method allows user to create an empty polynomial
    public Polynomial() {

    }

    //Method allows user to add a new coefficient at the next index
    public void AddToPolynomial(int Index, double Coefficient) {

        this.polynomial.add(Coefficient);

    }

    //Method allows user to set the value of a coefficient at the specified index
    public void setCoefficient(int Index, Double Coefficient) {

        this.polynomial.set(Index,Coefficient);
    }

    //Method returns coefficient at the given index
    public double getCoefficient(int Index) {

        return this.polynomial.get(Index);
    }

    //Method evaluates the polynomial for the given value of x
    public double evaluate(double xValue){

        double Value = 0.00;

        for (int i = 0; i < polynomial.size(); i++){

            Value += (polynomial.get(i) * pow(xValue, i));
        }
        return  Value;
    }

    // Method will add the current polynomial to another polynomial that will be multiplied by a scalar in the
    //multiplyByScalar method.
    public Polynomial addPolys(double Scalar, Polynomial otherPoly){

        Polynomial scaled = multiplyByScalar(Scalar,otherPoly);

        Polynomial resultantPoly = new Polynomial();

        int maxSize = Math.max(this.polynomial.size(), scaled.polynomial.size());

        for (int i = 0; i < maxSize; i++) {
            double a = (i < this.polynomial.size()) ? this.polynomial.get(i) : 0;
            double b = (i < scaled.polynomial.size()) ? scaled.polynomial.get(i) : 0;
            resultantPoly.AddToPolynomial(i, a + b);
        }

        return resultantPoly;
    }

    //Method will multiply the provided polynomial with the provided scalar and return the scaled polynomial.
    private Polynomial multiplyByScalar(double Scalar, Polynomial otherPoly){

        for(int i = 0; i < polynomial.size(); i++){

            double newCoefficient = otherPoly.getCoefficient(i)*Scalar;
            otherPoly.setCoefficient(i,(newCoefficient));
        }
        return otherPoly;
    }

    public Polynomial getDerivative(Polynomial poly)
    {
        Polynomial derivative = new Polynomial();
        for(int i = 1; i < poly.polynomial.size(); i++)
        {
            derivative.polynomial.add(i-1,(i*poly.getCoefficient(i)));
        }

         return derivative;

    }
    @Override
    public String toString(){

        StringBuilder sb = new StringBuilder();

        for (int i = polynomial.size() - 1; i >= 0; i--) {
            double c = polynomial.get(i);
            if (c == 0) continue;

            // sign
            if (sb.length() > 0) {
                sb.append(c > 0 ? "+" : "-");
            } else if (c < 0) {
                sb.append("-");
            }

            double abs = Math.abs(c);
            if (i == 0 || abs != 1) {
                sb.append(abs);
            }

            // variable and power: hide x^0, and show x^1 as just x
            if (i >= 1) sb.append("x");
            if (i > 1)  sb.append("^").append(i);
        }

        return sb.length() == 0 ? "0" : sb.toString();
    }
}
