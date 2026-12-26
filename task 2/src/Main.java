public class Main {

    public static void main(String[] args) {

        // create the first and second polynomial
        Polynomial first = new Polynomial();
        Polynomial second = new Polynomial();

        // add to polynomials
        first.AddToPolynomial(3,5);
        first.AddToPolynomial(7,-7);
        first.AddToPolynomial(2,3);

        second.AddToPolynomial(1,10);
        second.AddToPolynomial(5,4);
        second.AddToPolynomial(4,-2);

        // display polynomials
        System.out.println(first.toString());
        System.out.println(second.toString());

       //get coefficient of a polynomial at a specified index
        System.out.println(first.getCoefficient(0));

       //set coefficient of a polynomial at a specified index
        second.setCoefficient(2,13);
        System.out.println(second.toString());

        //evaluate a polynomial for a specified x value
        double evalResult = first.evaluate(2);
        double evalResult2 = second.evaluate(0);
        System.out.println(evalResult);
        System.out.println(evalResult2);
        System.out.println(first.evaluate(-1));

       //add 2 polynomials after one of the two polynomials has been multiplied by a given scalar
        Polynomial third = first.addPolys(2,second);
        System.out.println(third.toString());

        //find and display the derivative of a polynomial
        Polynomial derivativeFirst = new Polynomial();
        derivativeFirst = first.getDerivative(first);
        System.out.println(derivativeFirst.toString());

    }
}
