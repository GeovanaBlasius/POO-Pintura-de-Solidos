public class Piramide {
    public static final double RENDIMENTO = 4.76;
    public static final int LITROS_LATA = 18;
    public static final double TINTA1 = 127.90;
    public static final double TINTA2 = 258.98;
    public static final double TINTA3 = 344.34;

    private double h;
    private double ab;
    private double a1;

    public Piramide(double h, double ab) {
        this.h = h;
        this.ab = ab;
        this.a1 = Math.sqrt(Math.pow(h, 2) + Math.pow(ab, 2));
    }

    public double getA1() {
        return a1;
    }

    public double areaTriangulo() {
        return (ab * a1) / 2.0;
    }

    public double areaBase() {
        return ab * ab;
    }

    public double areaTotal() {
        return 4 * areaTriangulo() + areaBase();
    }

    public double volume() {
        return (1.0 / 3.0) * areaBase() * h;
    }

    public double litrosNecessarios() {
        return areaTotal() / RENDIMENTO;
    }

    public int latasNecessarias() {
        return (int) Math.ceil(litrosNecessarios() / LITROS_LATA);
    }

    public double precoTotal(int tipo) {
        double precoLata;
        switch (tipo) {
            case 1: precoLata = TINTA1; break;
            case 2: precoLata = TINTA2; break;
            case 3: precoLata = TINTA3; break;
            default: throw new IllegalArgumentException("Tipo inválido!");
        }
        return latasNecessarias() * precoLata;
    }
}
