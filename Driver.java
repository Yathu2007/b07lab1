import java.io.File;

public class Driver {
    public static void main(String [] args) throws Exception {
        Polynomial p = new Polynomial();
        System.out.println(p.evaluate(3));
        double [] c1 = {6, 5};
        int [] e1 = {0, 3};
        Polynomial p1 = new Polynomial(c1, e1);
        double [] c2 = {-2, -9};
        int [] e2 = {1, 4};
        Polynomial p2 = new Polynomial(c2, e2);
        Polynomial s = p1.add(p2);
        System.out.println("s(0.1) = " + s.evaluate(0.1));
        if(s.hasRoot(1))
            System.out.println("1 is a root of s");
        else
            System.out.println("1 is not a root of s");
        

        // Add test: unsorted exponents
        // (3x^4 -7) + (4x + 3x^3 + 2) = -5 + 4x + 3x^3 + 3x^4
        Polynomial pa_1 = new Polynomial(new double[]{3, -7}, new int[]{4, 0});
        Polynomial pb_1 = new Polynomial(new double[]{4, 3, 2}, new int[]{1, 3, 0});
        Polynomial sum = pa_1.add(pb_1);
        System.out.println(sum);

        // Multiply test 1:
        System.out.println("Polynomial 1: " + p1);
        System.out.println("Polynomial 2: " + p2);
        Polynomial m = p1.multiply(p2);

        System.out.println("product = " + m);

        // Multiply test 2:
        // (3x^4 - 2x^3 + 5x - 7)(4x^3 + x^2 - 6x + 2)
        Polynomial pA = new Polynomial(new double[]{3, -2, 5, -7}, new int[]{4, 3, 1, 0});
        Polynomial pB = new Polynomial(new double[]{4, 1, -6, 2}, new int[]{3, 2, 1, 0});
        Polynomial prod = pA.multiply(pB);
        System.out.println(prod);

        // read from file constructor
        Polynomial pf = new Polynomial(new File("b07.txt"));
        System.out.println("Polynomial from file: " + pf);

        // test saveToFile
        pf.saveToFile("b07_poly_saved.txt");

        Polynomial pf2 = new Polynomial(new File("b07_poly_saved.txt"));
        System.out.println("Reading previously saved file: " + pf2); // should equal pf

        // edge case
        Polynomial test = new Polynomial(new double[]{3, 7}, new int[]{4, 0});
        System.out.println(test);
    }
}