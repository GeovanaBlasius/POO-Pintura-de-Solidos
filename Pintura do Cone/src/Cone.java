public class Cone {
    // Constantes
    public static final double PI = 3.14;
    public static final double RENDIMENTO = 3.45; // m² por litro
    public static final double LATA_LITROS = 18;

    public static final double PRECO1 = 238.90;
    public static final double PRECO2 = 467.98;
    public static final double PRECO3 = 758.34;

    private double r;
    private double h;
    private int tipo;

    public Cone() {
        this(1, 1, 1); // padrão
    }

    public Cone(double raio, double altura) {
        this(raio, altura, 1);
    }

    public Cone(double raio, double altura, int tipoTinta) {
        this.r = raio;
        this.h = altura;
        this.tipo = tipoTinta;
    }

    public double getRaio() {
        return r;
    }

    public void setRaio(double r) {
        this.r = r;
    }

    public double getAltura() {
        return h;
    }

    public void setAltura(double h) {
        this.h = h;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public double geratriz() {
        return Math.sqrt(r * r + h * h);
    }

    public double areaFundo() {
        return PI * r * r;
    }

    public double areaLateral() {
        return PI * r * geratriz();
    }

    public double areaTotal() {
        return areaFundo() + areaLateral();
    }

    public double litros() {
        return areaTotal() * RENDIMENTO;
    }

    public int latas() {
        return (int) Math.ceil(litros() / LATA_LITROS);
    }

    public double precoTotal() {
        double preco = 0;
        if (tipo == 1) preco = PRECO1;
        if (tipo == 2) preco = PRECO2;
        if (tipo == 3) preco = PRECO3;
        return latas() * preco;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("– Cone\n");

        // Raio
        if (r % 1 == 0) sb.append("Raio: ").append((int) r).append("\n");
        else sb.append("Raio: ").append(r).append("\n");

        // Altura
        if (h % 1 == 0) sb.append("Altura: ").append((int) h).append("\n");
        else sb.append("Altura: ").append(h).append("\n");

        sb.append("Nível: ").append(tipo).append("\n");
        sb.append("—————————–\n");
        sb.append("Geratriz: ").append(geratriz()).append("\n");
        sb.append("—————————–\n");
        sb.append(String.format("Area do Fundo: %.2f  \n", areaFundo()));
        sb.append(String.format("Area Lateral Cone: %.2f  \n", areaLateral()));
        sb.append(String.format("Area Total: %.2f  \n", areaTotal()));
        sb.append("—————————–\n");
        sb.append("Litros: ").append(litros()).append("\n");
        sb.append("Latas: ").append(latas()).append("\n");
        sb.append("—————————–\n");
        sb.append("Preço Total: ").append(precoTotal()).append("\n");
        return sb.toString();
    }
}
