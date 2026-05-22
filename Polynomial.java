public class Polynomial {
    double[] coeff;

    public Polynomial() {
        coeff = new double[1];
    }

    public Polynomial(double[] coeff) {
        this.coeff = coeff;
    }

    public Polynomial add(Polynomial p) {
        double[] res_coeff;

        int poly_a_len = this.coeff.length;
        int poly_b_len = p.coeff.length;

        if (poly_a_len >= poly_b_len) {
            res_coeff = new double[poly_a_len];
        } else {
            res_coeff = new double[poly_b_len];
        }

        int i;

        for (i = 0; i < poly_a_len && i < poly_b_len; i++) {
            res_coeff[i] = this.coeff[i] + p.coeff[i];
        }

        while (i < poly_a_len) {
            res_coeff[i] = this.coeff[i];
            i++;
        }

        while (i < poly_b_len) {
            res_coeff[i] = p.coeff[i];
            i++;
        }

        Polynomial res = new Polynomial(res_coeff);

        return res;
    }

    public double evaluate(double x) {
        double res = 0.0;

        for (int i = 0; i < this.coeff.length; i++) {
            res += coeff[i] * Math.pow(x, i);
        }

        return res;
    }

    public boolean hasRoot(double x) {
        return this.evaluate(x) == 0.0;
    }
}