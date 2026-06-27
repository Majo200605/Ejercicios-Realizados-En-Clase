package figura;

public class PruebaInterfaz {
    public static void main(String[] args) {
        // Arreglo polimórfico usando la interfaz común
        IFigura[] figuras = new IFigura[3];

        figuras[0] = new Punto(7, 11);
        figuras[1] = new Circulo(22, 8, 3.5);
        figuras[2] = new Cilindro(10, 10, 3.3, 10.0);

        for (IFigura figuraActual : figuras) {
            System.out.println("Tipo de Objeto: " + figuraActual.obtenerNombre());
            System.out.println("Detalles: " + figuraActual.toString());
            System.out.printf("Área: %.2f\n", figuraActual.obtenerArea());
            System.out.printf("Volumen: %.2f\n", figuraActual.obtenerVolumen());
            System.out.println("-------------------------------------------");
        }
    }
}
