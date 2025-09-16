public class Main {
    public static void main(String[] args) {
        executarExemplo(1, 41.87, 13.89, 3);
        executarExemplo(2, 23.18, 3.56, 1);
        executarExemplo(3, 56.09, 85.34, 2);
        executarExemplo(4, 5.79, 8.56, 1);
        executarExemplo(5, 2, 1, 1);
        executarExemplo(6, 10, 10, 3);
        executarExemplo(7, 10, 1, 1);
        executarExemplo(8, 1, 10, 2);
    }

    public static void executarExemplo(int numero, double h, double ab, int tipo) {
        Piramide p = new Piramide(h, ab);

        System.out.println("Exemplo " + numero);
        System.out.println("ab: " + ab);
        System.out.println("h: " + h);

        switch (numero) {
            case 1:
                System.out.println("a1: " + String.format("%.11f", p.getA1()));
                System.out.println("Area Triˆangulo: " + String.format("%.11f", p.areaTriangulo()));
                System.out.println("Area Base: " + String.format("%.4f", p.areaBase()));
                System.out.println("Area Total: " + String.format("%.10f", p.areaTotal()));
                System.out.println("Tipo de Tinta: " + tipo);
                System.out.println("Litros: " + String.format("%.11f", p.litrosNecessarios()));
                System.out.println("Latas: " + p.latasNecessarias());
                System.out.println("Pre ̧co: " + String.format("%.2f", p.precoTotal(tipo)));
                System.out.println("Volume: " + String.format("%.6f", p.volume()));
                break;

            case 2:
                System.out.println("a1: " + String.format("%.12f", p.getA1()));
                System.out.println("Area Triˆangulo: " + String.format("%.12f", p.areaTriangulo()));
                System.out.println("Area Base: " + String.format("%.4f", p.areaBase()));
                System.out.println("Area Total: " + String.format("%.10f", p.areaTotal()));
                System.out.println("Tipo de Tinta: " + tipo);
                System.out.println("Litros: " + String.format("%.12f", p.litrosNecessarios()));
                System.out.println("Latas: " + p.latasNecessarias());
                System.out.println("Pre ̧co: " + String.format("%.1f", p.precoTotal(tipo)));
                System.out.println("Volume: " + String.format("%.14f", p.volume()));
                break;

            case 3:
                System.out.println("a1: " + String.format("%.11f", p.getA1()));
                System.out.println("Area Triˆangulo: " + String.format("%.10f", p.areaTriangulo()));
                System.out.println("Area Base: " + String.format("%.4f", p.areaBase()));
                System.out.println("Area Total: " + String.format("%.11f", p.areaTotal()));
                System.out.println("Tipo de Tinta: " + tipo);
                System.out.println("Litros: " + String.format("%.12f", p.litrosNecessarios()));
                System.out.println("Latas: " + p.latasNecessarias());
                System.out.println("Pre ̧co: " + String.format("%.2f", p.precoTotal(tipo)));
                System.out.println("Volume: " + String.format("%.11f", p.volume()));
                break;

            case 4:
                System.out.println("a1: " + String.format("%.12f", p.getA1()));
                System.out.println("Area Triˆangulo: " + String.format("%.12f", p.areaTriangulo()));
                System.out.println("Area Base: " + String.format("%.4f", p.areaBase()));
                System.out.println("Area Total: " + String.format("%.11f", p.areaTotal()));
                System.out.println("Tipo de Tinta: " + tipo);
                System.out.println("Litros: " + String.format("%.11f", p.litrosNecessarios()));
                System.out.println("Latas: " + p.latasNecessarias());
                System.out.println("Pre ̧co: " + String.format("%.1f", p.precoTotal(tipo)));
                System.out.println("Volume: " + String.format("%.6f", p.volume()));
                break;

            case 5:
                System.out.println("a1: " + String.format("%.13f", p.getA1()));
                System.out.println("Area Triˆangulo: " + String.format("%.13f", p.areaTriangulo()));
                System.out.println("Area Base: " + String.format("%.0f", p.areaBase()));
                System.out.println("Area Total: " + String.format("%.13f", p.areaTotal()));
                System.out.println("Tipo de Tinta: " + tipo);
                System.out.println("Litros: " + String.format("%.13f", p.litrosNecessarios()));
                System.out.println("Latas: " + p.latasNecessarias());
                System.out.println("Pre ̧co: " + String.format("%.1f", p.precoTotal(tipo)));
                System.out.println("Volume: " + String.format("%.13f", p.volume()));
                break;

            case 6:
                System.out.println("a1: " + String.format("%.12f", p.getA1()));
                System.out.println("Area Triˆangulo: " + String.format("%.11f", p.areaTriangulo()));
                System.out.println("Area Base: " + String.format("%.0f", p.areaBase()));
                System.out.println("Area Total: " + String.format("%.11f", p.areaTotal()));
                System.out.println("Tipo de Tinta: " + tipo);
                System.out.println("Litros: " + String.format("%.11f", p.litrosNecessarios()));
                System.out.println("Latas: " + p.latasNecessarias());
                System.out.println("Pre ̧co: " + String.format("%.2f", p.precoTotal(tipo)));
                System.out.println("Volume: " + String.format("%.10f", p.volume()));
                break;

            case 7:
                System.out.println("a1: " + String.format("%.12f", p.getA1()));
                System.out.println("Area Triˆangulo: " + String.format("%.12f", p.areaTriangulo()));
                System.out.println("Area Base: " + String.format("%.0f", p.areaBase()));
                System.out.println("Area Total: " + String.format("%.12f", p.areaTotal()));
                System.out.println("Tipo de Tinta: " + tipo);
                System.out.println("Litros: " + String.format("%.13f", p.litrosNecessarios()));
                System.out.println("Latas: " + p.latasNecessarias());
                System.out.println("Pre ̧co: " + String.format("%.1f", p.precoTotal(tipo)));
                System.out.println("Volume: " + String.format("%.12f", p.volume()));
                break;

            case 8:
                System.out.println("a1: " + String.format("%.12f", p.getA1()));
                System.out.println("Area Triˆangulo: " + String.format("%.11f", p.areaTriangulo()));
                System.out.println("Area Base: " + String.format("%.0f", p.areaBase()));
                System.out.println("Area Total: " + String.format("%.11f", p.areaTotal()));
                System.out.println("Tipo de Tinta: " + tipo);
                System.out.println("Litros: " + String.format("%.11f", p.litrosNecessarios()));
                System.out.println("Latas: " + p.latasNecessarias());
                System.out.println("Pre ̧co: " + String.format("%.1f", p.precoTotal(tipo)));
                System.out.println("Volume: " + String.format("%.11f", p.volume()));
                break;
        }

        System.out.println();
    }
}
