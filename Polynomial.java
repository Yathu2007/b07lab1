import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintStream;

public class Polynomial {
    double[] coeff;
    int[] exp;

    public Polynomial() {
        coeff = new double[1];
        exp = new int[1];
    }

    public Polynomial(double[] coeff) {
        int len = 0;

        for (int i = 0; i < coeff.length; i++) {
            if (coeff[i] != 0) len++;
        }

        this.coeff = new double[len];
        this.exp = new int[len];

        int j = 0;

        for (int i = 0; i < coeff.length; i++) {
            if (coeff[i] != 0) {
                this.coeff[j] = coeff[i];
                this.exp[j] = i;
                j++;
            }
        }
    }

    public Polynomial(double[] coeff, int[] exp) {
        int len = 0;

        for (int i = 0; i < coeff.length; i++) {
            if (coeff[i] != 0) len++;
        }

        this.coeff = new double[len];
        this.exp = new int[len];

        int j = 0;

        for (int i = 0; i < coeff.length; i++) {
            if (coeff[i] != 0) {
                this.coeff[j] = coeff[i];
                this.exp[j] = exp[i];
                j++;
            }
        }
    }

    public Polynomial(File f) throws Exception {
        BufferedReader input = new BufferedReader(new FileReader(f));
        String line = input.readLine();

        String[] arr = line.split("(?=[+-])");
        String[] args;

        coeff = new double[arr.length];
        exp = new int[arr.length];
        
        for (int i = 0; i < arr.length; i++) {
            String expression = arr[i];
            args = expression.split("[x]");
            coeff[i] = Double.parseDouble(args[0]);

            if (args.length == 2) {
                exp[i] = Integer.parseInt(args[1]);
            } else {
                exp[i] = 0;
            }
        }

        input.close();
    }

    public Polynomial add(Polynomial p) {
        
        int poly_a_len = this.coeff.length;
        int poly_b_len = p.coeff.length;

        int res_exp_max = 0;

        for (int e1 : this.exp) {
            if (e1 > res_exp_max) res_exp_max = e1;
        }
        
        for (int e2 : p.exp) {
            if (e2 > res_exp_max) res_exp_max = e2;
        }
        
        
        double[] res_coeff = new double[res_exp_max + 1];

        for (int i = 0; i < poly_a_len; i++) {
            res_coeff[this.exp[i]] = this.coeff[i];
        }

        for (int i = 0; i < poly_b_len; i++) {
            res_coeff[p.exp[i]] += p.coeff[i];
        }

        Polynomial res = new Polynomial(res_coeff);

        return res;
    }

    public double evaluate(double x) {
        double res = 0.0;

        for (int i = 0; i < coeff.length; i++) {
            res += coeff[i] * Math.pow(x, exp[i]);
        }

        return res;
    }

    public boolean hasRoot(double x) {
        return this.evaluate(x) == 0.0;
    }

    public Polynomial multiply(Polynomial p2) {
        int max_e1 = 0;
        int max_e2 = 0;

        for (int e1 : this.exp) {
            if (e1 > max_e1) max_e1 = e1;
        }
        
        for (int e2 : p2.exp) {
            if (e2 > max_e2) max_e2 = e2;
        }
        
        int res_exp_max = max_e1 + max_e2;

        double[] res_coeff = new double[res_exp_max + 1];

        int new_exp;


        for (int i = 0; i < coeff.length; i++) {
            for (int j = 0; j < p2.coeff.length; j++) {
                new_exp = exp[i] + p2.exp[j];
                res_coeff[new_exp] += coeff[i] * p2.coeff[j];
            }
        }

        return new Polynomial(res_coeff);
    }

    public void saveToFile(String filename) throws Exception {
        PrintStream ps = new PrintStream(filename);
        ps.println(this.toString());
        ps.close();
    }

    @Override
    public String toString() {
        String[] expressions = new String[coeff.length];

        for (int i = 0; i < coeff.length; i++) {
            String sign = (coeff[i] > 0 && i > 0 ? "+" : "");

            if (exp[i] == 0) {
                expressions[i] = sign + coeff[i];
            }
            else {
                expressions[i] = sign + coeff[i] + "x" + exp[i];
            }
        }

        return String.join("", expressions);
    }
}