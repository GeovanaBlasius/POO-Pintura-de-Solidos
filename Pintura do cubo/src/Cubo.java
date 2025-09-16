public class Cubo {

    public static final double PRECO1 = 101.90;
    public static final double PRECO2 = 212.45;
    public static final double PRECO3 = 345.56;
    public static final double LATA_LITROS = 18;

    private double lado;
    private double rendimento;
    private int tipo;

    public Cubo() {
        this(1, 1, 1);
    }

    public Cubo(double lado, double rendimento) {
        this(lado, rendimento, 1);
    }

    public Cubo(double lado, double rendimento, int tipo) {
        setLado(lado);
        setRendimento(rendimento);
        setTipo(tipo);
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        if (lado <= 0) throw new IllegalArgumentException("O lado deve ser positivo.");
        this.lado = lado;
    }

    public double getRendimento() {
        return rendimento;
    }

    public void setRendimento(double rendimento) {
        if (rendimento <= 0) throw new IllegalArgumentException("Rendimento deve ser positivo.");
        this.rendimento = rendimento;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        if (tipo < 1 || tipo > 3) throw new IllegalArgumentException("Tipo de tinta inválido (1,2,3).");
        this.tipo = tipo;
    }

    public double areaBase() {
        return lado * lado;
    }

    public double areaTotal() {
        return 6 * areaBase();
    }

    public double volume() {
        return Math.pow(lado, 3);
    }

    public double diagonal() {
        return lado * Math.sqrt(3);
    }

    public double litros() {
        return areaTotal() / rendimento;
    }

    public double latas() {
        return Math.ceil(litros() / LATA_LITROS);
    }

    public double valorTotal() {
        double preco = 0;
        if (tipo == 1) preco = PRECO1;
        if (tipo == 2) preco = PRECO2;
        if (tipo == 3) preco = PRECO3;
        return latas() * preco;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("a : ").append(lado).append("\n");
        sb.append("Rendimento : ").append(rendimento).append("\n");
        sb.append("Tipo de Tinta : ").append(tipo).append("\n");
        sb.append("————————–\n");
        sb.append("Area da Base : ").append(areaBase()).append("  ´\n");
        sb.append("Area Total : ").append(areaTotal()).append("  ´\n");
        sb.append("Volume : ").append(volume()).append("\n");
        sb.append("Diagonal do Cubo : ").append(diagonal()).append("\n");
        sb.append("Litros de Tinta: ").append(litros()).append("\n");
        sb.append("Latas de Tinta: ").append(latas()).append("\n");
        sb.append("Valor Total: ").append(valorTotal()).append("\n");
        return sb.toString();
    }
}
